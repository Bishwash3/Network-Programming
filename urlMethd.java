import java.net.URI;
import java.net.URL;

public class urlMethd {
    public static void main(String[] args) {
        try {
            URI u1uri = URI.create("https://www.google.com");
            URL u1 = u1uri.toURL();

            URI u2uri = new URI("https", "www.google.com", "/search?q=java", null);
            URL u2 = u2uri.toURL();

            URI u3uri = new URI("https", "www.google.com", "/search?q=java", null);
            URL u3 = u3uri.toURL();

            URI baseUri = URI.create("https://www.google.com");
            // URL base = baseUri.toURL();
            URL u4 = baseUri.resolve("about").toURL();

            System.out.println("u1 = " + u1);
            System.out.println("u2 = " + u2);
            System.out.println("u3 = " + u3);
            System.out.println("u4 = " + u4);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
