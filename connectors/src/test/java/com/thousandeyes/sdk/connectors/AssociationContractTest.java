package com.thousandeyes.sdk.connectors;

import com.sun.net.httpserver.HttpServer;
import com.thousandeyes.sdk.client.NativeApiClient;
import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.serialization.JSON;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Exercises all association endpoints with enriched, legacy and empty responses. */
class AssociationContractTest {
    record Endpoint(String api, String method, String verb, String path, String field, String type, String target) {}
    @Test void associationResponsesRemainNavigableAndCompatible() throws Exception {
        var endpoints = List.of(
            new Endpoint("OperationConnectorsApi", "getOperationConnectors", "GET", "/operations/opentelemetry/resource-id/connectors", "connectors", "splunk-hec", "/connectors/splunk-hec/assigned-id"),
            new Endpoint("OperationConnectorsApi", "setOperationConnectors", "PUT", "/operations/opentelemetry/resource-id/connectors", "connectors", "splunk-hec", "/connectors/splunk-hec/assigned-id"),
            new Endpoint("PanoramaConnectorsApi", "getPanoramaConnectorOperations", "GET", "/connectors/panorama/resource-id/operations", "operations", "agent", ""),
            new Endpoint("PanoramaConnectorsApi", "setPanoramaConnectorOperations", "PUT", "/connectors/panorama/resource-id/operations", "operations", "agent", ""),
            new Endpoint("GenericConnectorsApi", "listGenericConnectorOperations", "GET", "/connectors/generic/resource-id/operations", "operations", "webhook", "/operations/webhooks/assigned-id"),
            new Endpoint("GenericConnectorsApi", "setGenericConnectorOperations", "PUT", "/connectors/generic/resource-id/operations", "operations", "webhook", "/operations/webhooks/assigned-id"),
            new Endpoint("CyberArkConjurConnectorsApi", "getConjurConnectorOperations", "GET", "/connectors/conjur/resource-id/operations", "operations", "credential-vault", "/operations/credential-vault/assigned-id"),
            new Endpoint("CyberArkConjurConnectorsApi", "setConjurConnectorOperations", "PUT", "/connectors/conjur/resource-id/operations", "operations", "credential-vault", "/operations/credential-vault/assigned-id"),
            new Endpoint("OpenTelemetryConnectorsApi", "listOpenTelemetryConnectorOperations", "GET", "/connectors/opentelemetry/resource-id/operations", "operations", "opentelemetry", "/operations/opentelemetry/assigned-id"),
            new Endpoint("OpenTelemetryConnectorsApi", "setOpenTelemetryConnectorOperations", "PUT", "/connectors/opentelemetry/resource-id/operations", "operations", "opentelemetry", "/operations/opentelemetry/assigned-id"),
            new Endpoint("SplunkHecConnectorsApi", "listSplunkHecConnectorOperations", "GET", "/connectors/splunk-hec/resource-id/operations", "operations", "opentelemetry", "/operations/opentelemetry/assigned-id"),
            new Endpoint("SplunkHecConnectorsApi", "setSplunkHecConnectorOperations", "PUT", "/connectors/splunk-hec/resource-id/operations", "operations", "opentelemetry", "/operations/opentelemetry/assigned-id")
        );
        var mapper = new JSON().getMapper();
        for (var endpoint : endpoints) for (var state : List.of("enriched", "legacy", "empty")) {
            var ids = state.equals("empty") ? List.<String>of() : List.of("assigned-id");
            var payload = new LinkedHashMap<String, Object>();
            payload.put("items", ids);
            if (!state.equals("legacy")) {
                var links = endpoint.target().isEmpty() ? Map.of() : Map.of("self", Map.of("href", "https://api.thousandeyes.com/v7" + endpoint.target()));
                payload.put(endpoint.field(), state.equals("empty") ? List.of() : List.of(Map.of("id", "assigned-id", "type", endpoint.type(), "_links", links)));
            }
            var body = mapper.writeValueAsString(payload).getBytes(StandardCharsets.UTF_8);
            var failure = new AtomicReference<Throwable>();
            var server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
            server.createContext("/", exchange -> {
                try {
                    assertEquals(endpoint.verb(), exchange.getRequestMethod());
                    assertEquals(endpoint.path(), exchange.getRequestURI().getPath());
                    if (endpoint.verb().equals("PUT")) assertEquals(mapper.valueToTree(ids), mapper.readTree(exchange.getRequestBody()));
                    exchange.getResponseHeaders().set("Content-Type", "application/hal+json");
                    exchange.sendResponseHeaders(200, body.length);
                    exchange.getResponseBody().write(body);
                } catch (Throwable error) { failure.set(error); }
                finally { exchange.close(); }
            });
            server.start();
            try {
                var client = NativeApiClient.builder().baseUri("http://127.0.0.1:" + server.getAddress().getPort()).bearerToken("test-token").build();
                var apiClass = Class.forName("com.thousandeyes.sdk.connectors." + endpoint.api());
                var requestClass = Class.forName(apiClass.getName() + "$" + Character.toUpperCase(endpoint.method().charAt(0)) + endpoint.method().substring(1) + "Request");
                var builder = requestClass.getMethod("builder").invoke(null);
                builder.getClass().getMethod("id", String.class).invoke(builder, "resource-id");
                if (endpoint.field().equals("connectors")) builder.getClass().getMethod("type", String.class).invoke(builder, "opentelemetry");
                if (endpoint.verb().equals("PUT")) builder.getClass().getMethod("requestBody", List.class).invoke(builder, ids);
                if (endpoint.method().equals("setConjurConnectorOperations")) builder.getClass().getMethod("confirmDisabledObjects", Boolean.class).invoke(builder, false);
                var request = builder.getClass().getMethod("build").invoke(builder);
                var result = apiClass.getMethod(endpoint.method(), requestClass).invoke(apiClass.getConstructor(com.thousandeyes.sdk.client.ApiClient.class).newInstance(client), request);
                assertNull(failure.get(), endpoint.method() + "/" + state);
                if (endpoint.field().equals("connectors")) {
                    assertInstanceOf(ConnectorAssignments.class, result);
                    assertEquals(ids, ((ConnectorAssignments) result).getItems());
                    if (state.equals("enriched")) assertInstanceOf(ConnectorReference.class, ((ConnectorAssignments) result).getConnectors().get(0));
                } else {
                    assertInstanceOf(OperationAssignments.class, result);
                    assertEquals(ids, ((OperationAssignments) result).getItems());
                    if (state.equals("enriched")) assertInstanceOf(OperationReference.class, ((OperationAssignments) result).getOperations().get(0));
                }
                var wire = mapper.valueToTree(result);
                if (state.equals("enriched")) {
                    assertEquals(endpoint.type(), wire.path(endpoint.field()).get(0).path("type").asString());
                    assertEquals("assigned-id", wire.path(endpoint.field()).get(0).path("id").asString());
                    if (!endpoint.target().isEmpty()) assertEquals("https://api.thousandeyes.com/v7" + endpoint.target(), wire.path(endpoint.field()).get(0).path("_links").path("self").path("href").asString());
                } else if (state.equals("empty")) assertTrue(wire.path(endpoint.field()).isArray() && wire.path(endpoint.field()).isEmpty());
            } finally { server.stop(0); }
        }
        assertTrue(ConnectorAssignments.class.getMethod("getItems").isAnnotationPresent(Deprecated.class));
        assertTrue(OperationAssignments.class.getMethod("getItems").isAnnotationPresent(Deprecated.class));
    }
}
