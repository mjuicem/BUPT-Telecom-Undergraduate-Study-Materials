import java.net.*; 
import java.io.*;
public class Server { 
	public static final int PORT=2333;
	public static void main(String[] args) throws Exception {
		ServerSocket s=new ServerSocket(PORT);
		System.out.println("start");
		try{
			Socket socket=s.accept();//等待有人接入 阻塞 blocked
			try {
				System.out.println("connect: "+socket);
				BufferedReader in=new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socket.getOutputStream())), true);
				while(true) {
					String str=in.readLine();
					if(str==null||str.equals("END")) {
						break;
					}
					else {
						System.out.println("Echoing: " + str); 
						out.println(str);
					}
				}
			}
			finally {
				System.out.println("closing...");
				socket.close();
			}
		} finally {
			s.close();
		}
	}
}