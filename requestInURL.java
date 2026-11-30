// Program to demonstrate protected instance fields which defines how the client will communicate  with server 

import java.net.*;
import java.io.*;

public class requestInURL {

    public static void main(String[] args) throws Exception {

        // 1. DoInput - Reading webpage
        URI uri = new URI("https://example.com");
        URL url = uri.toURL();

        URLConnection con = url.openConnection();

        con.setDoInput(true);

        System.out.println("Do Input: " + con.getDoInput());

        BufferedReader br = new BufferedReader(
                new InputStreamReader(con.getInputStream()));

        String line;

        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();


        // 2. DoOutput - Sending form data
        URI uri2 = new URI("https://httpbin.org/post");
        URL url2 = uri2.toURL();

        URLConnection con2 = url2.openConnection();

        con2.setDoInput(true);
        con2.setDoOutput(true);
        con2.setAllowUserInteraction(false);
        con2.setUseCaches(true);

        System.out.println("\nDo Input: " + con2.getDoInput());
        System.out.println("Do Output: " + con2.getDoOutput());
        System.out.println("Allow User Interaction: "
                + con2.getAllowUserInteraction());
        System.out.println("Use Caches: " + con2.getUseCaches());

        con2.setRequestProperty("Content-Type",
                "application/x-www-form-urlencoded");

        try (OutputStream os = con2.getOutputStream()) {

            String data = "username=Ram&password=12345";

            os.write(data.getBytes("UTF-8"));
        }

        BufferedReader br2 = new BufferedReader(
                new InputStreamReader(con2.getInputStream()));

        while ((line = br2.readLine()) != null) {
            System.out.println(line);
        }

        br2.close();


        // 3. AllowUserInteraction - Password authentication
        URI uri3 = new URI(
                "https://httpbin.org/basic-auth/Ram/12345");

        URL url3 = uri3.toURL();

        URLConnection con3 = url3.openConnection();

        con3.setAllowUserInteraction(false);

        Authenticator.setDefault(new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {

                return new PasswordAuthentication(
                        "Ram",
                        "12345".toCharArray()
                );
            }
        });

        System.out.println("\nAllow User Interaction: "
                + con3.getAllowUserInteraction());

        BufferedReader br3 = new BufferedReader(
                new InputStreamReader(con3.getInputStream()));

        while ((line = br3.readLine()) != null) {
            System.out.println(line);
        }

        br3.close();

    }
}
