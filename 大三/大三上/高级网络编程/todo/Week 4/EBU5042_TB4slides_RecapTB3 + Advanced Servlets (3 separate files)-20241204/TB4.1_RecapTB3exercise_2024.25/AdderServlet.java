// This is ONLY a guideline solution.

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class AdderServlet extends HttpServlet {
  protected void doPost(HttpServletRequest request, HttpServletResponse response)
	         	throws IOException,ServletException {
    try {
      String value1 = request.getParameter("Num1");
      String value2 = request.getParameter("Num2");
      int sum = Integer.parseInt(value1) + Integer.parseInt(value2);
      sendPage(response, "Result = " + sum);
    }
    catch (NumberFormatException e) {
      sendPage(response,"*** Invalid entry! ***");
    }
  }
  private void sendPage(HttpServletResponse reply, String result
          throws IOException {
    reply.setContentType("text/HTML");
    PrintWriter out = reply.getWriter();
    out.println("<HTML> <HEAD> <TITLE>Result</TITLE> </HEAD> ");
    out.println("<BODY><CENTER><H1>" + result + "</H1></CENTER>");
    out.println("</BODY>  </HTML>");
    out.close();
  }
}