<%@page import="java.sql.*" %>

<%!int m;%>
<%!String n;%>
<%!float s;%>

<%
  m = Integer.parseInt(request.getParameter("m"));
  n=request.getParameter("n");
  s=Float.valueOf(request.getParameter("s"));
  
//etapes de connexion

try
{
    Class.forName("oracle.jdbc.driver.OracleDriver");
    Connection con=null;
    con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","lpgl","marah");
    Statement s1 = con.createStatement();
    String req="insert into employe values("+m+",'"+n+"',"+s+")";
    int res=s1.executeUpdate(req);
     ServletContext ct = request.getServletContext();
    RequestDispatcher dis = ct.getRequestDispatcher("/index.html");
    dis.forward(request, response);
}

catch(ClassNotFoundException e)
{
    out.println("err pilote");
}

catch(SQLException dd)
{
    out.println("err de connexion ou requete");
}
%>