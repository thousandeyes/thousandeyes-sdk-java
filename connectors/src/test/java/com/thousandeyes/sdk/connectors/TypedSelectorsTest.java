package com.thousandeyes.sdk.connectors;

import com.thousandeyes.sdk.connectors.model.*;
import com.thousandeyes.sdk.serialization.JSON;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TypedSelectorsTest {
    @Test void onlyApplicableSelectorGettersExist() throws Exception {
        assertSelectorGetters(OpenTelemetryMetricV1Selectors.class, Set.of("getNetworkAppSyntheticsTests", "getEndpointExperienceTests"));
        assertSelectorGetters(OpenTelemetryMetricV2Selectors.class, Set.of("getNetworkAppSyntheticsTests", "getEndpointExperienceTests", "getEndpointAgents"));
        assertSelectorGetters(OpenTelemetryTraceV2Selectors.class, Set.of("getNetworkAppSyntheticsTests"));
        assertEquals(OpenTelemetryMetricV1Selectors.class, OpenTelemetryMetricV1Input.class.getMethod("getSelectors").getReturnType());
        assertEquals(OpenTelemetryMetricV2Selectors.class, OpenTelemetryMetricV2Input.class.getMethod("getSelectors").getReturnType());
        assertEquals(OpenTelemetryTraceV2Selectors.class, OpenTelemetryTraceV2Input.class.getMethod("getSelectors").getReturnType());
        assertThrows(NoSuchMethodException.class, () -> OpenTelemetryLogV2Input.class.getMethod("getSelectors"));
    }

    private void assertSelectorGetters(Class<?> model, Set<String> expected) {
        var actual = Arrays.stream(model.getDeclaredMethods()).map(method -> method.getName())
            .filter(name -> name.startsWith("get")).collect(Collectors.toSet());
        assertEquals(expected, actual);
    }

    @Test void typedConstructionAndEmptySelectionsRoundTrip() {
        var mapper = new JSON().getMapper();
        var tests = new OpenTelemetryTestSelectors().testIds(List.of()).tagIds(List.of("67890"));
        var v1 = new OpenTelemetryMetricV1Input().sources(List.of(OpenTelemetryMetricV1Source.TEST_RESULT))
            .selectors(new OpenTelemetryMetricV1Selectors().networkAppSyntheticsTests(tests).endpointExperienceTests(null));
        var v2 = new OpenTelemetryMetricV2Input().sources(List.of(OpenTelemetryMetricV2Source.LOCAL_NETWORK))
            .selectors(new OpenTelemetryMetricV2Selectors().endpointAgents(new OpenTelemetryEndpointAgentSelectors().tagIds(List.of())));
        var trace = new OpenTelemetryTraceV2Input().sources(List.of(OpenTelemetryTraceV2Source.HAR))
            .selectors(new OpenTelemetryTraceV2Selectors().networkAppSyntheticsTests(tests));
        for (var input : List.of(v1, v2, trace)) {
            var raw = mapper.writeValueAsString(input);
            var decoded = mapper.readValue(raw, input.getClass());
            assertEquals(mapper.readTree(raw), mapper.readTree(mapper.writeValueAsString(decoded)));
        }
        var wire = mapper.readTree(mapper.writeValueAsString(v1));
        assertTrue(wire.get("selectors").get("networkAppSyntheticsTests").get("testIds").isEmpty());
    }
}
