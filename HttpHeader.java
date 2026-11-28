import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.List;
import java.util.Map;

public class HttpHeader {
    public static void main(String[] args) throws IOException {
        String address = args.length > 0 ? args[0] : "https://example.com/";
        URL url = URI.create(address).toURL();
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setConnectTimeout(10000);
        connection.setReadTimeout(10000);
        connection.setRequestProperty("User-Agent", "HttpHeaderExample/1.0");

        try {
            System.out.println("URL: " + url);
            System.out.println("Response code: " + connection.getResponseCode());

            String[] headerNames = {"Content-Type", "Content-Length", "Date"};
            System.out.println("\nSelected response headers:");
            for (String name : headerNames) {
                String value = connection.getHeaderField(name);
                System.out.println(name + ": " + (value == null ? "Not provided" : value));
            }

            System.out.println("\nAll response headers:");
            for (Map.Entry<String, List<String>> header : connection.getHeaderFields().entrySet()) {
                String name = header.getKey() == null ? "Status" : header.getKey();
                for (String value : header.getValue()) {
                    System.out.println(name + ": " + value);
                }
            }
        } finally {
            connection.disconnect();
        }
    }
}
