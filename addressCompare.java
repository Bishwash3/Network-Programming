import java.net.InetAddress;
import java.io.IOException;
import java.net.UnknownHostException;

public class addressCompare {
    public static void main(String[] args) {
        try {
            InetAddress firstAddress = InetAddress.getByName("localhost");
            InetAddress secondAddress = InetAddress.getByName("127.0.0.1");

            String firstAddressString = firstAddress.toString();
            String secondAddressString = secondAddress.toString();
            int firstHashCode = firstAddress.hashCode();
            int secondHashCode = secondAddress.hashCode();
            boolean firstReachable = firstAddress.isReachable(2000);
            boolean secondReachable = secondAddress.isReachable(2000);

            System.out.println("First address: " + firstAddressString);
            System.out.println("Second address: " + secondAddressString);
            System.out.println("Addresses are equal: " + firstAddress.equals(secondAddress));
            System.out.println("First hash code: " + firstHashCode);
            System.out.println("Second hash code: " + secondHashCode);
            System.out.println("Hash codes are equal: "
                    + (firstHashCode == secondHashCode));
            System.out.println("First address is reachable: " + firstReachable);
            System.out.println("Second address is reachable: " + secondReachable);
        } catch (UnknownHostException e) {
            System.out.println("Could not resolve the address: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Could not check reachability: " + e.getMessage());
        }
    }
}
