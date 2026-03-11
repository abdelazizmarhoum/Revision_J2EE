<%@page import="java.util.*" %>
<%!int c; %>
<%!String n; %>
<%!float s; %>
<%!String ch; %>
<%!ArrayList tab = new ArrayList(); %>


<%
ch=request.getParameter("choix");

if (ch.equals("Ajout"))
{
    //ajout
    
    c=Integer.parseInt(request.getParameter("c"));
    n=request.getParameter("n");
    s=Float.valueOf(request.getParameter("s"));
    modele.client cc= new modele.client(c,n,s);
    tab.add(cc);
    
    ServletContext ct = request.getServletContext();
    RequestDispatcher dis = ct.getRequestDispatcher("/serv1");
    dis.forward(request, response);
    
}
else
{
    //liste
    
    out.println("<html>");
     out.println("<head><title></title></head>");
      out.println("<body>");
       out.println("<center>");
        out.println("<h1>Liste des clients</h1>");
         out.println("<table border='2'>");
          out.println("<tr>");
           out.println("<td>");
            out.println("Code");
            out.println("</td>");
            
            out.println("<td>");
            out.println("Nom");
            out.println("</td>");
            
            out.println("<td>");
            out.println("Solde");
            out.println("</td>");
           out.println("</tr>");
           
           Iterator<modele.client> it=tab.iterator();
           
           while(it.hasNext())
           {
           modele.client val=it.next();
           out.println("<tr>");
           out.println("<td>");
            out.println(""+val.code);
            out.println("</td>");
            
            out.println("<td>");
            out.println(""+val.no);
            out.println("</td>");
            
            out.println("<td>");
            out.println(""+val.solde);
            out.println("</td>");
           out.println("</tr>");
           
           
           }
           
           
          out.println("</table>");
        out.println("</center>");
       out.println("</body>");
     out.println("</html>");
    
    
    
}

    %>
  





