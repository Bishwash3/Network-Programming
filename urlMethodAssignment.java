import java.net.URL;

public class urlMethodAssignment {
    public static void main(String[] args) throws Exception {

        URL url = new URL(
            "https://example.com/site/Shop/Product/item.html?category=electronics&id=12345#details"
        );

        // URL information
        System.out.println("URL: " + url);
        System.out.println("Protocol: " + url.getProtocol());
        System.out.println("Authority: " + url.getAuthority());
        System.out.println("User Info: " + url.getUserInfo());
        System.out.println("Host: " + url.getHost());
        System.out.println("Port: " + url.getPort());
        System.out.println("Default Port: " + url.getDefaultPort());
        System.out.println("Path: " + url.getPath());
        System.out.println("Query: " + url.getQuery());
        System.out.println("File: " + url.getFile());
        System.out.println("Reference: " + url.getRef());
        System.out.println("External Form: " + url.toExternalForm());

    }
}