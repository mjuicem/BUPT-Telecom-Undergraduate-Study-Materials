import java.io.*;
import java.net.*;

public class MyServer{
    ServerSocket ss = new ServerSocket( 8080);
    try{
        Socket s = ss.accept();
        try{
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(s.getOutputStream())),true);
            String inline;
            while((inline = in.readLine())!= null){
                int number = Integer.parseInt(inline);
                if(number == -1){
                    break;
                }
                char character = (char) number;
                out.println(character);
            }
        }
        
        
    }catch(IOException e){

    }finally{
        s.close();
}
