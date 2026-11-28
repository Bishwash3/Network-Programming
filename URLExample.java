import java.net.*;
import java.io.*;

public class URLExample {

    public static void main(String[] args) throws Exception {

        URL url = new URI(
            "https://example.com/"
        ).toURL();

        URLConnection connection = url.openConnection();

        System.out.println("Connection created.");

        System.out.println("Path: " + url.getPath());

        System.out.println("Query: " + url.getQuery());

        System.out.println("File: " + url.getFile());

        try {
            InputStream input = url.openStream();

            int data;

            System.out.println("\nData from URL:");

            while ((data = input.read()) != -1) {
                System.out.print((char) data);
            }

            input.close();

            Object content = url.getContent();
            System.out.println("\n\nContent: " + content);
            System.out.println("\n\nContent Type: " + connection.getContentType());
            System.out.println("Content Length: " + connection.getContentLength());
            System.out.println("Content Encoding: " + connection.getContentEncoding());
            System.out.println("Last Modified: " + connection.getLastModified());
            System.out.println("Expiration: " + connection.getExpiration());
            System.out.println("Date: " + connection.getDate());
            System.out.println("Content-Length: " + connection.getHeaderField("content-length"));
            
        } catch (FileNotFoundException e) {
            System.out.println("The URL is unavailable or the resource was not found.");
            System.out.println(e.getMessage());
        }
    }
}