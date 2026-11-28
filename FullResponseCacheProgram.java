import com.sun.net.httpserver.HttpServer;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class FullResponseCacheProgram {

    // 1. Custom ResponseCache implementation
    static class InMemoryResponseCache extends ResponseCache {

        private static class CachedItem {
            final Map<String, List<String>> headers;
            final byte[] body;

            CachedItem(Map<String, List<String>> headers, byte[] body) {
                this.headers = headers;
                this.body = body;
            }
        }

        private final Map<URI, CachedItem> store = new ConcurrentHashMap<>();

        // Called BEFORE sending the request over the network
        @Override
        public CacheResponse get(URI uri, String rqstMethod, Map<String, List<String>> rqstHeaders) {
            if (!"GET".equalsIgnoreCase(rqstMethod)) {
                return null;
            }

            CachedItem item = store.get(uri);
            if (item == null) {
                System.out.println("[Cache.get] MISS -> Fetching from server...");
                return null;
            }

            System.out.println("[Cache.get] HIT  -> Serving from cache (server not contacted)");
            return new CacheResponse() {
                @Override
                public Map<String, List<String>> getHeaders() {
                    return item.headers;
                }

                @Override
                public InputStream getBody() {
                    return new ByteArrayInputStream(item.body);
                }
            };
        }

        // Called AFTER receiving a fresh response from the server
        @Override
        public CacheRequest put(URI uri, URLConnection conn) {
            System.out.println("[Cache.put] Recording response stream...");
            Map<String, List<String>> headers = new HashMap<>(conn.getHeaderFields());

            return new CacheRequest() {
                private final ByteArrayOutputStream buffer = new ByteArrayOutputStream() {
                    @Override
                    public void close() throws IOException {
                        super.close();
                        store.put(uri, new CachedItem(headers, toByteArray()));
                        System.out.println("[Cache.put] Saved " + size() + " bytes to cache.");
                    }
                };

                @Override
                public OutputStream getBody() {
                    return buffer;
                }

                @Override
                public void abort() {
                    System.out.println("[Cache.put] Aborted caching for " + uri);
                }
            };
        }
    }

    // 2. Main method: starts a local server, registers the cache, and makes 2 requests
    public static void main(String[] args) throws Exception {
        // Start a simple local HTTP server on a random free port
        HttpServer server = HttpServer.create(new InetSocketAddress(0), 0);
        int port = server.getAddress().getPort();

        server.createContext("/hello", exchange -> {
            System.out.println("  >> [Server] Received request from client!");
            byte[] response = ("Hello! Server timestamp: " + System.currentTimeMillis())
                    .getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, response.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response);
            }
        });
        server.start();

        try {
            // Register our ResponseCache globally
            ResponseCache.setDefault(new InMemoryResponseCache());

            URL url = URI.create("http://localhost:" + port + "/hello").toURL();

            // FIRST CALL: Hits the server and caches the response
            System.out.println("=== CALL 1 ===");
            System.out.println("Client received: " + sendGetRequest(url));

            Thread.sleep(500); // Pause briefly so timestamps would differ if server ran again

            // SECOND CALL: Served from cache (notice identical timestamp & no server log)
            System.out.println("\n=== CALL 2 ===");
            System.out.println("Client received: " + sendGetRequest(url));

        } finally {
            server.stop(0);
        }
    }

    // Helper method to perform a GET request using URLConnection
    private static String sendGetRequest(URL url) throws IOException {
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
            return reader.readLine();
        }
    }
}