import java.net.*; 
public class IPFinder{ 
    public static void main(String[] args) throws Exception {
        String domainName= "www.baidu.com";
        InetAddress a = InetAddress.getByName(domainName); 
        System.out.println(a);
    }
}