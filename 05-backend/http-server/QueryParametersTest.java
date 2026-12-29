import java.util.List;
import java.util.Map;

/** Dependency-free checks for QueryParameters. Run with: java QueryParametersTest */
public final class QueryParametersTest {
    private QueryParametersTest() {
    }

    public static void main(String[] args) {
        check(QueryParameters.parse(null).isEmpty(), "null query should be empty");
        check(QueryParameters.parse("").isEmpty(), "empty query should be empty");

        Map<String, List<String>> parsed =
                QueryParameters.parse("q=hello+world&tag=java&tag=spring&flag&empty=");
        check(parsed.get("q").equals(List.of("hello world")), "plus should decode to space");
        check(parsed.get("tag").equals(List.of("java", "spring")),
                "duplicate keys should preserve all values and order");
        check(parsed.get("flag").equals(List.of("")), "key without equals should have empty value");
        check(parsed.get("empty").equals(List.of("")), "explicit empty value should be preserved");

        Map<String, List<String>> unicode =
                QueryParameters.parse("keyword=%ED%95%9C%EA%B8%80&x=a%26b");
        check(unicode.get("keyword").equals(List.of("한글")), "UTF-8 should decode correctly");
        check(unicode.get("x").equals(List.of("a&b")), "encoded ampersand must stay in value");

        expectIllegalArgument(() -> QueryParameters.parse("bad=%ZZ"),
                "malformed percent escape should fail");
        expectUnsupported(() -> parsed.put("new", List.of("value")),
                "result map should be immutable");
        expectUnsupported(() -> parsed.get("tag").add("duplicate"),
                "value lists should be immutable");

        System.out.println("All QueryParameters tests passed (11 checks).");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void expectIllegalArgument(Runnable action, String message) {
        try {
            action.run();
            throw new AssertionError(message);
        } catch (IllegalArgumentException expected) {
            // Expected invalid query component.
        }
    }

    private static void expectUnsupported(Runnable action, String message) {
        try {
            action.run();
            throw new AssertionError(message);
        } catch (UnsupportedOperationException expected) {
            // Expected immutable collection.
        }
    }
}
