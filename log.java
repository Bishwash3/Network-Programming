import java.io.*;

public class log {
    public static void main(String[] args) {
        try {
            FileInputStream fis = new FileInputStream("log.txt");
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader br = new BufferedReader(isr);

            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();

                if (!line.isEmpty()) {
                    String code = line.substring(line.lastIndexOf(" ") + 1);

                    if (code.equals("200")) {
                        System.out.println("200 - OK");
                    } else if (code.equals("401")) {
                        System.out.println("401 - Unauthorized");
                    } else if (code.equals("403")) {
                        System.out.println("403 - Forbidden");
                    } else if (code.equals("404")) {
                        System.out.println("404 - Not Found");
                    } else if (code.equals("500")) {
                        System.out.println("500 - Internal Server Error");
                    } else if (code.equals("503")) {
                        System.out.println("503 - Service Unavailable");
                    } else {
                        System.out.println(code + " - Unknown");
                    }
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
