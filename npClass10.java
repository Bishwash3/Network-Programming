import java.net.URL;
import java.net.URI;
import java.net.URLConnection;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
public class npClass10 {
    public static void main(String[] args) throws Exception {
        URL url = new URI(
            "https://google.com"
        ).toURL();

        URLConnection connection = url.openConnection();
        System.out.println("Connection created.");

        InputStream input = connection.getInputStream();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(input))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
        catch (Exception e) {
            System.out.println("Error reading from the URL: " + e.getMessage());
        }

    }
}
