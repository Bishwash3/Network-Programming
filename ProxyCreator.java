import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class ProxyCreator {
    public static void main(String[] args) throws IOException {
        SocketAddress proxyAddress = new InetSocketAddress("127.0.0.1", 8080);
        Proxy httpProxy = new Proxy(Proxy.Type.HTTP, proxyAddress);

        URL url = URI.create("https://example.com/").toURL();
        HttpURLConnection connection = (HttpURLConnection) url.openConnection(httpProxy);
        connection.setRequestMethod("GET");
        connection.setConnectTimeout(10000);
        connection.setReadTimeout(10000);

        int status = connection.getResponseCode();
        System.out.println("HTTP proxy: " + httpProxy);
        System.out.println("Request URL: " + url);
        System.out.println("Response status: " + status);

        InputStream responseStream = status < 400
                ? connection.getInputStream()
                : connection.getErrorStream();
        if (responseStream != null) {
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(responseStream, StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            }
        }
        connection.disconnect();
    }
}
