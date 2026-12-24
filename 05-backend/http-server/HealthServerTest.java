import com.sun.net.httpserver.HttpServer;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/** Small dependency-free integration test for HealthServer. */
public final class HealthServerTest {
    private HealthServerTest() {
    }

    public static void main(String[] args) throws Exception {
        HttpServer server = HealthServer.create(0);
        server.start();

        try {
            int port = server.getAddress().getPort();
            HttpClient client = HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(2))
                    .build();

            HttpResponse<String> health = send(client, port, "GET", "/health");
            check(health.statusCode() == 200, "GET /health should return 200");
            check("{\"status\":\"UP\"}\n".equals(health.body()),
                    "health response body should be JSON");
            check(health.headers().firstValue("Content-Type").orElse("")
                    .startsWith("application/json"), "health response should declare JSON content type");

            HttpResponse<String> wrongMethod = send(client, port, "POST", "/health");
            check(wrongMethod.statusCode() == 405, "POST /health should return 405");
            check("GET".equals(wrongMethod.headers().firstValue("Allow").orElse("")),
                    "405 response should advertise GET in Allow header");

            HttpResponse<String> missing = send(client, port, "GET", "/missing");
            check(missing.statusCode() == 404, "unknown path should return 404");

            System.out.println("All HealthServer tests passed (3 scenarios).");
        } finally {
            server.stop(0);
        }
    }

    private static HttpResponse<String> send(HttpClient client, int port, String method, String path)
            throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://127.0.0.1:" + port + path))
                .timeout(Duration.ofSeconds(2))
                .method(method, HttpRequest.BodyPublishers.noBody())
                .build();
        return client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
