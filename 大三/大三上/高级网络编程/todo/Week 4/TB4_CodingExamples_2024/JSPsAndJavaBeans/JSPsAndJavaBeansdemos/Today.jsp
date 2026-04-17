<%@ page import="todaybean.TodayBean" %>
<%-- This .jsp file is held in folder inside webapps/MyApp. --%>
<%-- Bean held in the todaybean folder inside classes; --%>
<%-- has package name todaybean. --%>

<html>
  <body>
    <H2>The past is a foreign country</H2>
    <jsp:useBean id="today" scope="request" class="todaybean.TodayBean" /> 
    <H2>Date on server is: <%= today.getDate() %></H2>

    <H2>Date on client is: 
    <script>
      d=new Date();
      document.write(d.toGMTString());
    </script></H2>
  </body>
</html>