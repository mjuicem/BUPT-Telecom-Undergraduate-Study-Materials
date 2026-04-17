package web;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

/** Servlet that creates Excel spreadsheet comparing
 * apples and oranges.
 * Taken from: http://pdf.coreservlets.com/HTTP-Response-Headers.pdf
 */
public class ApplesAndOranges extends HttpServlet {
   public void doGet(HttpServletRequest request, HttpServletResponse response)
                    throws ServletException, IOException {
      response.setContentType("application/vnd.ms-excel");
      PrintWriter out = response.getWriter();
      out.println("\tQ1\tQ2\tQ3\tQ4\tTotal");
      out.println("Apples\t78\t87\t92\t29\t=SUM(B2:E2)");
      out.println("Oranges\t77\t86\t93\t30\t=SUM(B3:E3)");
      out.close();
   }
}