import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

/**
 * Minimal HTTP server that exposes GET /health.
 * Uses the JDK's built-in HttpServer so no external dependency is required.
 */
public final class HealthServer {
    private static final byte[] HEALTH_RESPONSE = "{\"status\":\"UP\"}\n"
            .getBytes(StandardCharsets.UTF_8);

    private HealthServer() {
    }

    static HttpServer create(int port) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", port), 0);
        server.createContext("/", HealthServer::handle);
        return server;
    }

    private static void handle(HttpExchange exchange) throws IOException {
        try (exchange) {
            if (!"/health".equals(exchange.getRequestURI().getPath())) {
                send(exchange, 404, "application/json; charset=utf-8", "{\"error\":\"not_found\"}\n");
                return;
            }

            if (!"GET".equals(exchange.getRequestMethod())) {
                exchange.getResponseHeaders().set("Allow", "GET");
                send(exchange, 405, "application/json; charset=utf-8",
                        "{\"error\":\"method_not_allowed\"}\n");
                return;
            }

            send(exchange, 200, "application/json; charset=utf-8", HEALTH_RESPONSE);
        }
    }

    private static void send(HttpExchange exchange, int status, String contentType, String body)
            throws IOException {
        send(exchange, status, contentType, body.getBytes(StandardCharsets.UTF_8));
    }

    private static void send(HttpExchange exchange, int status, String contentType, byte[] body)
            throws IOException {
        exchange.getResponseHeaders().set("Content-Type", contentType);
        exchange.sendResponseHeaders(status, body.length);
        try (OutputStream output = exchange.getResponseBody()) {
            output.write(body);
        }
    }

    public static void main(String[] args) throws IOException {
        int port = args.length == 0 ? 8080 : Integer.parseInt(args[0]);
        if (port < 0 || port > 65535) {
            throw new IllegalArgumentException("Port must be between 0 and 65535");
        }

        HttpServer server = create(port);
        server.start();
        System.out.printf("Health server listening at http://127.0.0.1:%d/health%n",
                server.getAddress().getPort());
    }
}
