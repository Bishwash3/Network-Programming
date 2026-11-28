import java.net.InetAddress;
import java.net.UnknownHostException;

public class inetExample {
    public static void main(String[] args) {
        String[] hosts = {
            "localhost",
            "127.0.0.1",
            "192.168.1.1",
            "8.8.8.8",
            "1.1.1.1",
            "www.example.com",
            "www.google.com",
            "www.microsoft.com",
            "224.0.0.1",
            "::1"
        };

        for (int index = 0; index < hosts.length; index++) {
            try {
                InetAddress address = InetAddress.getByName(hosts[index]);

                System.out.println("\nAddress " + (index + 1) + ": " + hosts[index]);
                System.out.println("Host name: " + address.getHostName());
                System.out.println("Canonical host name: " + address.getCanonicalHostName());
                System.out.println("IP address: " + address.getHostAddress());
                System.out.println("Loopback: " + address.isLoopbackAddress());
                System.out.println("Private/site-local: " + address.isSiteLocalAddress());
                System.out.println("Multicast: " + address.isMulticastAddress());
            } catch (UnknownHostException e) {
                System.out.println("\nAddress " + (index + 1) + ": " + hosts[index]);
                System.out.println("Could not resolve this address.");
            }
        }
    }
}