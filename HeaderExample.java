import java.net.URL;
import java.net.URLConnection;
import java.net.URI;

public class HeaderExample {
    public static void main(String[] args) throws Exception {
        URL url = new URI("https://google.com").toURL();
        URLConnection connection = url.openConnection();

        connection.connect();

        String contentType = connection.getHeaderField("Content-Type");
        System.out.println("Content-Type: " + contentType);

        System.out.println("\nAll Header Fields:");

        for (int i = 0; ; i++) {
            String key = connection.getHeaderFieldKey(i);
            String value = connection.getHeaderField(i);

            if (key == null && value == null) {
                break;
            }

            System.out.println(key + " : " + value);
        }
    }
}
