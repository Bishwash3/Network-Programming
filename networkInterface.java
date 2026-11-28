import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

public class networkInterface {
	public static void main(String[] args) {
		try {
			Enumeration<NetworkInterface> address = NetworkInterface.getNetworkInterfaces();

			while (address.hasMoreElements()) {
				NetworkInterface networkInterface = address.nextElement();
				System.out.println("Name: " + networkInterface.getName());
				System.out.println("Display name: " + networkInterface.getDisplayName());
			}
		} catch (SocketException e) {
			System.out.println("Could not read network interfaces: " + e.getMessage());
		}
	}
}
