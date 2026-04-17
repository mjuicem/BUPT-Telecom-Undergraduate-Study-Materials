<html>
  <head>
    <script>
      function squareit(n) { return n*n; }
    </script>
  </head>
  <body>
    <H2>The past is a foreign country</H2>
    <jsp:useBean id="today" scope="request" class="todaybean.TodayBean" /> 
    <H2>Date on server is: <%= today.getDate() %></H2>
    <H2>Date on client is: 
      <%
         out.println("<script>" + "d=new Date(); document.write(d.toGMTString());" + "</script>");
       %>
    </H2>
    <script>
      document.write(squareit(3));
    </script>
  </body>
</html>