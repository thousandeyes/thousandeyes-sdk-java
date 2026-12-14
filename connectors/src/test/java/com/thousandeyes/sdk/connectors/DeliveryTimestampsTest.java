package com.thousandeyes.sdk.connectors;

import com.thousandeyes.sdk.connectors.model.OpenTelemetryOperation;
import com.thousandeyes.sdk.serialization.JSON;
import java.time.OffsetDateTime;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DeliveryTimestampsTest {
    @Test void timestampResponsesRoundTrip() throws Exception {
        var mapper = new JSON().getMapper();
        var variants = new String[][] {{"metric","v1","test-result"},{"metric","v2","test-result"},{"log","v2","activity-log"},{"trace","v2","har"}};
        var states = new String[] {
            "",
            ",\"lastSuccess\":null,\"lastFailure\":null",
            ",\"lastSuccess\":\"2026-12-14T12:34:56Z\",\"lastFailure\":\"2026-12-14T11:22:33Z\"",
            ",\"lastSuccess\":\"2026-12-14T12:34:56.789Z\",\"lastFailure\":\"2026-12-14T11:22:33.456Z\"",
            ",\"lastSuccess\":\"2026-12-14T13:34:56.789+01:00\",\"lastFailure\":\"2026-12-14T06:22:33.456-05:00\""
        };
        for (var variant : variants) {
            for (var state : states) {
                var payload = String.format("{\"name\":\"timestamps\",\"enabled\":false,\"signal\":\"%s\",\"dataModelVersion\":\"%s\",\"input\":{\"sources\":[\"%s\"]}%s}", variant[0], variant[1], variant[2], state);
                var expected = mapper.readTree(payload);
                var value = mapper.readValue(payload, OpenTelemetryOperation.class);
                var wrapper = value.getActualInstance();
                var leaf = wrapper.getClass().getMethod("getActualInstance").invoke(wrapper);
                var actual = mapper.readTree(mapper.writeValueAsString(value));
                assertFalse(actual.get("enabled").asBoolean());
                for (var field : new String[] {"lastSuccess", "lastFailure"}) {
                    var getter = leaf.getClass().getMethod("get" + Character.toUpperCase(field.charAt(0)) + field.substring(1));
                    assertEquals(OffsetDateTime.class, getter.getReturnType());
                    var decoded = (OffsetDateTime) getter.invoke(leaf);
                    if (!expected.has(field) || expected.get(field).isNull()) { assertNull(decoded); continue; }
                    var instant = OffsetDateTime.parse(expected.get(field).asString()).toInstant();
                    assertNotNull(decoded);
                    assertEquals(instant, decoded.toInstant());
                    assertTrue(actual.get(field).isString());
                    assertEquals(instant, OffsetDateTime.parse(actual.get(field).asString()).toInstant());
                }
            }
        }
    }
}
