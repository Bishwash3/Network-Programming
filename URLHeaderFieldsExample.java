import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

public class URLHeaderFieldsExample {
    public static void main(String[] args) throws IOException {
        String address = args.length > 0 ? args[0] : "https://example.com/";
        URL url = URI.create(address).toURL();
        URLConnection connection = url.openConnection();
        connection.setConnectTimeout(10000);
        connection.setReadTimeout(10000);

        System.out.println("URL: " + url);

        String[] headerNames = {"Content-Type", "Content-Length", "Date"};
        System.out.println("\nSelected header fields:");
        for (String name : headerNames) {
            String value = connection.getHeaderField(name);
            System.out.println(name + ": " + (value == null ? "Not provided" : value));
        }

        System.out.println("\nAll response header fields:");
        Map<String, List<String>> headers = connection.getHeaderFields();
        for (Map.Entry<String, List<String>> header : headers.entrySet()) {
            String name = header.getKey() == null ? "Status" : header.getKey();
            for (String value : header.getValue()) {
                System.out.println(name + ": " + value);
            }
        }
    }
}
