import java.net.*;

public class PasswordURL {

    public static void main(String[] args) throws Exception {

        URL url = new URL("https://example.com");
        URLConnection con = url.openConnection();


        con.setDoInput(true);
        con.setDoOutput(true);
        con.setAllowUserInteraction(true);
        con.setUseCaches(false);


        System.out.println("Do Input: " + con.getDoInput());

        System.out.println("Do Output: " + con.getDoOutput());

        System.out.println("Allow User Interaction: " + con.getAllowUserInteraction());

        System.out.println("Use Caches: " + con.getUseCaches());
    }
}