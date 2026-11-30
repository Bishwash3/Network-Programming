import java.net.URL;
import java.net.URLConnection;
import java.net.URI;

public class URLMethodsExample {
    public static void main(String[] args) throws Exception {
        URL url = new URL(
            "https://example.com:443/site/Product/item.html?category=electronics&id=12345#details"
        );

        System.out.println("toString(): " + url.toString());
        System.out.println("toExternalForm(): " + url.toExternalForm());

        System.out.println("\nURL components:");
        System.out.println("getProtocol(): " + url.getProtocol());
        System.out.println("getAuthority(): " + url.getAuthority());
        System.out.println("getUserInfo(): " + url.getUserInfo());
        System.out.println("getHost(): " + url.getHost());
        System.out.println("getPort(): " + url.getPort());
        System.out.println("getDefaultPort(): " + url.getDefaultPort());
        System.out.println("getPath(): " + url.getPath());
        System.out.println("getQuery(): " + url.getQuery());
        System.out.println("getFile(): " + url.getFile());
        System.out.println("getRef(): " + url.getRef());

        URI uri = url.toURI();
        System.out.println("\ntoURI(): " + uri);

        // URL firstUrl = new URL("https://example.com/index.html");
        // URL secondUrl = new URL("https://example.com/index.html");
        // System.out.println("equals(): " + firstUrl.equals(secondUrl));
        // System.out.println("sameFile(): " + firstUrl.sameFile(secondUrl));

        // URLConnection connection = url.openConnection();
        // System.out.println("\nopenConnection(): " + connection.getClass().getSimpleName());
        // System.out.println("openConnection URL: " + connection.getURL());
    }
}