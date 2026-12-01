
import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(8000);

        System.out.println("Server started on port 8000");

        Socket s = ss.accept();

        System.out.println("Client connected successfully!");


        BufferedReader br = new BufferedReader(
            new InputStreamReader(s.getInputStream())
        );

        String msg = br.readLine();

        System.out.println("Message from client: " + msg);

        PrintWriter pw = new PrintWriter(
            s.getOutputStream(), true
        );

        pw.println("Hello Client, Welcome!");

        System.out.println("Message sent to client!");

        s.close();
        ss.close();
    }
}
