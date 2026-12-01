
import java.io.*;
import java.net.*;

public class client {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 8000);

        PrintWriter pw = new PrintWriter(
            s.getOutputStream(), true
        );

        pw.println("Hello Server, How are you?");

        System.out.println("Message sent successfully!");

         BufferedReader br = new BufferedReader(
            new InputStreamReader(s.getInputStream())
        );

        String msg = br.readLine();

        System.out.println("Message from server: " + msg);

        s.close();
    }
}
