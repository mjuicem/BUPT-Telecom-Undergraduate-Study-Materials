import java.net.*;

public class IPFinder {
    public static void main(String[] args) {
        try {
            String domainName = "www.qmul.ac.uk";
            InetAddress ip = InetAddress.getByName(domainName);
            System.out.println("IP Address: " + ip.getHostAddress());
        } catch (UnknownHostException e) {
            System.err.println("Unable to find IP address for the domain: " + e.getMessage());
        }
    }
}
