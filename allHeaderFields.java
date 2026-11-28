import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;

public class allHeaderFields {
    public static void main(String[] args) throws IOException {
        String address = args.length > 0 ? args[0] : "https://example.com/";
        URL url = URI.create(address).toURL();
        URLConnection connection = url.openConnection();
        connection.setConnectTimeout(10000);
        connection.setReadTimeout(10000);
        connection.connect();

        System.out.println("URL: " + url);
        System.out.println("\nAll header fields:");

        for (int i = 0; ; i++) {
            String name = connection.getHeaderFieldKey(i);
            String value = connection.getHeaderField(i);

            if (name == null && value == null) {
                break;
            }

            if (name == null) {
                System.out.println("Status: " + value);
            } else {
                System.out.println(name + ": " + value);
            }
        }
    }
}
