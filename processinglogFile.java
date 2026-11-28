import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class processinglogFile {
    public static void main(String[] args) {
      try {
        FileInputStream FISR = new FileInputStream("log.txt");
        InputStreamReader ISR = new InputStreamReader(FISR);
        BufferedReader br = new BufferedReader(ISR);
        String line;

        while ((line = br.readLine()) != null ) {
            System.out.println(line);
        }
      } catch (IOException e) {
       System.out.println("Error: " + e.getMessage());
      }
    }
}
