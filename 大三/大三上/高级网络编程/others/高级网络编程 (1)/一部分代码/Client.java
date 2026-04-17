import java.net.*; 
import java.io.*;
public class Client { 
	public static final int PORT=2333;
	public static void main(String[] args) throws Exception {
		InetAddress addr= InetAddress.getByName(null); 
		System.out.println("addr= " + addr);
		Socket socket=new Socket(addr,2333);
		try{
			System.out.println("socket: "+socket);
			BufferedReader in=new BufferedReader(new InputStreamReader(socket.getInputStream()));
			PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter( socket.getOutputStream())), true);
			for(int i=1;i<=10;i++){
				out.println("Message"+i);
				String str=in.readLine();
				System.out.println(str);
			}
			out.println("END");
		} finally {
			socket.close();
		}
	}
}