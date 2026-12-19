package com.thousandeyes.sdk.connectors;

import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.serialization.JSON;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Handwritten regression coverage for typed construction and both discriminators. */
class OperationContractTest {
    @Test void typedVariantsRoundTripWithDisabledIntent() {
        var mapper = new JSON().getMapper();
        {
            var leaf = new OpenTelemetryMetricV1Operation().name("contract").enabled(false)
                .signal(OpenTelemetryMetricV1Operation.SignalEnum.METRIC)
                .dataModelVersion(OpenTelemetryMetricV1Operation.DataModelVersionEnum.V1)
                .input(new OpenTelemetryMetricV1Input().sources(List.of(OpenTelemetryMetricV1Source.TEST_RESULT)))
                .processors(new OpenTelemetryMetricV1Processors().filter(new OpenTelemetryMetricV1Filter().attributes(new OpenTelemetryMetricV1AttributesFilter().exclude(List.of(V1MetricAttributeFilterName.AGENT_NAME))).metrics(new OpenTelemetryMetricV1MetricsFilter().exclude(List.of(V1MetricFilterName.HTTP_METRICS_AVAILABILITY))).testTypes(new OpenTelemetryTestTypesFilter().include(List.of(TestType.HTTP_SERVER)))));
            var value = new OpenTelemetryOperation(new OpenTelemetryMetricOperation(leaf));
            String wire = mapper.writeValueAsString(value);
            assertFalse(mapper.readTree(wire).get("enabled").asBoolean());
            var filters = mapper.readTree(wire).get("processors").get("filter");
            assertNotNull(filters.get("attributes"));
            for (String old : List.of("testTypesFilter", "metricsFilter", "attributesFilter")) {
                assertFalse(filters.has(old));
            }
            var decoded = mapper.readValue(wire, OpenTelemetryOperation.class);
            assertInstanceOf(OpenTelemetryMetricV1Operation.class, ((OpenTelemetryMetricOperation) decoded.getActualInstance()).getActualInstance());
            assertEquals(mapper.readTree(wire), mapper.readTree(mapper.writeValueAsString(decoded)));
        }
        {
            var leaf = new OpenTelemetryMetricV2Operation().name("contract").enabled(false)
                .signal(OpenTelemetryMetricV2Operation.SignalEnum.METRIC)
                .dataModelVersion(OpenTelemetryMetricV2Operation.DataModelVersionEnum.V2)
                .input(new OpenTelemetryMetricV2Input().sources(List.of(OpenTelemetryMetricV2Source.TEST_RESULT)))
                .processors(new OpenTelemetryMetricV2Processors().filter(new OpenTelemetryMetricV2Filter().attributes(new OpenTelemetryMetricV2AttributesFilter().exclude(List.of(V2MetricAttributeFilterName.SERVER_ADDRESS))).metrics(new OpenTelemetryMetricV2MetricsFilter().exclude(List.of(V2MetricFilterName.HTTP_SERVER_REQUEST_DURATION))).testTypes(new OpenTelemetryTestTypesFilter().include(List.of(TestType.HTTP_SERVER)))));
            var value = new OpenTelemetryOperation(new OpenTelemetryMetricOperation(leaf));
            String wire = mapper.writeValueAsString(value);
            assertFalse(mapper.readTree(wire).get("enabled").asBoolean());
            var filters = mapper.readTree(wire).get("processors").get("filter");
            assertNotNull(filters.get("attributes"));
            for (String old : List.of("testTypesFilter", "metricsFilter", "attributesFilter")) {
                assertFalse(filters.has(old));
            }
            var decoded = mapper.readValue(wire, OpenTelemetryOperation.class);
            assertInstanceOf(OpenTelemetryMetricV2Operation.class, ((OpenTelemetryMetricOperation) decoded.getActualInstance()).getActualInstance());
            assertEquals(mapper.readTree(wire), mapper.readTree(mapper.writeValueAsString(decoded)));
        }
        {
            var leaf = new OpenTelemetryLogV2Operation().name("contract").enabled(false)
                .signal(OpenTelemetryLogV2Operation.SignalEnum.LOG)
                .dataModelVersion(OpenTelemetryLogV2Operation.DataModelVersionEnum.V2)
                .input(new OpenTelemetryLogV2Input().sources(List.of(OpenTelemetryLogV2Source.ACTIVITY_LOG)))
                .processors(new OpenTelemetryLogV2Processors().filter(new OpenTelemetryLogV2Filter().attributes(new OpenTelemetryLogV2AttributesFilter().exclude(List.of(V2LogAttributeFilterName.USER_EMAIL)))));
            var value = new OpenTelemetryOperation(new OpenTelemetryLogOperation(leaf));
            String wire = mapper.writeValueAsString(value);
            assertFalse(mapper.readTree(wire).get("enabled").asBoolean());
            var filters = mapper.readTree(wire).get("processors").get("filter");
            assertNotNull(filters.get("attributes"));
            for (String old : List.of("testTypesFilter", "metricsFilter", "attributesFilter")) {
                assertFalse(filters.has(old));
            }
            var decoded = mapper.readValue(wire, OpenTelemetryOperation.class);
            assertInstanceOf(OpenTelemetryLogOperation.class, decoded.getActualInstance());
            assertInstanceOf(OpenTelemetryLogV2Operation.class, ((OpenTelemetryLogOperation) decoded.getActualInstance()).getActualInstance());
            assertEquals(mapper.readTree(wire), mapper.readTree(mapper.writeValueAsString(decoded)));
        }
        {
            var leaf = new OpenTelemetryTraceV2Operation().name("contract").enabled(false)
                .signal(OpenTelemetryTraceV2Operation.SignalEnum.TRACE)
                .dataModelVersion(OpenTelemetryTraceV2Operation.DataModelVersionEnum.V2)
                .input(new OpenTelemetryTraceV2Input().sources(List.of(OpenTelemetryTraceV2Source.HAR)))
                .processors(new OpenTelemetryTraceV2Processors().filter(new OpenTelemetryTraceV2Filter().attributes(new OpenTelemetryTraceV2AttributesFilter().exclude(List.of(V2TraceAttributeFilterName.CLOUD_PROVIDER))).testTypes(new OpenTelemetryTestTypesFilter().include(List.of(TestType.HTTP_SERVER)))));
            var value = new OpenTelemetryOperation(new OpenTelemetryTraceOperation(leaf));
            String wire = mapper.writeValueAsString(value);
            assertFalse(mapper.readTree(wire).get("enabled").asBoolean());
            var filters = mapper.readTree(wire).get("processors").get("filter");
            assertNotNull(filters.get("attributes"));
            for (String old : List.of("testTypesFilter", "metricsFilter", "attributesFilter")) {
                assertFalse(filters.has(old));
            }
            var decoded = mapper.readValue(wire, OpenTelemetryOperation.class);
            assertInstanceOf(OpenTelemetryTraceOperation.class, decoded.getActualInstance());
            assertInstanceOf(OpenTelemetryTraceV2Operation.class, ((OpenTelemetryTraceOperation) decoded.getActualInstance()).getActualInstance());
            assertEquals(mapper.readTree(wire), mapper.readTree(mapper.writeValueAsString(decoded)));
        }
    }
    @Test void omittedAndEmptyOptionalSettingsRemainUsable() {
        var mapper = new JSON().getMapper();
        String minimal = """
            {"name":" leading","enabled":false,"signal":"metric","dataModelVersion":"v2",
             "input":{"sources":["test-result"],"selectors":null},
             "processors":{"filter":{"testTypes":{"include":[]}}}}
            """;
        var value = mapper.readValue(minimal, OpenTelemetryOperation.class);
        var leaf = value.getOpenTelemetryMetricOperation().getOpenTelemetryMetricV2Operation();
        assertFalse(leaf.getEnabled());
        assertTrue(leaf.getProcessors().getFilter().getTestTypes().getInclude().isEmpty());
    }
    @Test void catalogSizesAndMixedCollection() {
        assertEquals(34, V1MetricFilterName.values().length);
        assertEquals(78, V2MetricFilterName.values().length);
        assertEquals(54, V1MetricAttributeFilterName.values().length);
        assertEquals(87, V2MetricAttributeFilterName.values().length);
        assertEquals(8, V2LogAttributeFilterName.values().length);
        assertEquals(39, V2TraceAttributeFilterName.values().length);
        var mapper = new JSON().getMapper();
        String wire = """
          {"items":[{"name":"metric","enabled":false,"signal":"metric","dataModelVersion":"v1","input":{"sources":["test-result"]}},
                    {"name":"log","enabled":false,"signal":"log","dataModelVersion":"v2","input":{"sources":["activity-log"]}}]}
          """;
        var list = mapper.readValue(wire, OpenTelemetryOperations.class);
        assertEquals(2, list.getItems().size());
        assertInstanceOf(OpenTelemetryMetricOperation.class, list.getItems().get(0).getActualInstance());
        assertInstanceOf(OpenTelemetryLogOperation.class, list.getItems().get(1).getActualInstance());
        assertInstanceOf(OpenTelemetryLogV2Operation.class, list.getItems().get(1).getOpenTelemetryLogOperation().getActualInstance());
        for (String auth : List.of(
            "{\"type\":\"basic\",\"username\":\"u\",\"password\":\"p\"}",
            "{\"type\":\"bearer-token\",\"token\":\"t\"}",
            "{\"type\":\"oauth-client-credentials\",\"oauthClientId\":\"i\",\"oauthClientSecret\":\"s\",\"oauthTokenUrl\":\"https://auth.example.com/token\"}"
        )) {
            assertNotNull(mapper.readValue(auth, OpenTelemetryConnectorAuthentication.class).getActualInstance());
        }
    }

    @Test void emptySourcesRoundTrip() {
        var mapper = new JSON().getMapper();
        for (String metadata : List.of("\"signal\":\"metric\",\"dataModelVersion\":\"v1\"", "\"signal\":\"metric\",\"dataModelVersion\":\"v2\"", "\"signal\":\"trace\",\"dataModelVersion\":\"v2\"")) {
            String wire = "{\"name\":\"empty\",\"enabled\":false," + metadata + ",\"input\":{\"sources\":[]}}";
            var decoded = mapper.readValue(wire, OpenTelemetryOperation.class);
            assertTrue(mapper.readTree(mapper.writeValueAsString(decoded)).get("input").get("sources").isEmpty());
        }
    }
}
