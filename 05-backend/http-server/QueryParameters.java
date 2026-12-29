import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Parses an application/x-www-form-urlencoded query string.
 * Duplicate keys are preserved in encounter order.
 */
public final class QueryParameters {
    private QueryParameters() {
    }

    public static Map<String, List<String>> parse(String rawQuery) {
        if (rawQuery == null || rawQuery.isEmpty()) {
            return Map.of();
        }

        Map<String, List<String>> parameters = new LinkedHashMap<>();
        for (String pair : rawQuery.split("&", -1)) {
            if (pair.isEmpty()) {
                continue;
            }

            int separator = pair.indexOf('=');
            String rawName = separator < 0 ? pair : pair.substring(0, separator);
            String rawValue = separator < 0 ? "" : pair.substring(separator + 1);
            String name = decode(rawName);
            String value = decode(rawValue);

            parameters.computeIfAbsent(name, ignored -> new ArrayList<>()).add(value);
        }

        Map<String, List<String>> result = new LinkedHashMap<>();
        parameters.forEach((name, values) ->
                result.put(name, Collections.unmodifiableList(new ArrayList<>(values))));
        return Collections.unmodifiableMap(result);
    }

    private static String decode(String value) {
        try {
            return URLDecoder.decode(value, StandardCharsets.UTF_8);
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException("Malformed URL-encoded query component: " + value,
                    exception);
        }
    }
}
