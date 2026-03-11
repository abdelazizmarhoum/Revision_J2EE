
<%!String n; %>
<%!String a; %>
<%!float  s; 



<%
    n=request.getParameter("n");
    a=request.getParameter("a");
    s=Float.valueOf(request.getParameter("s"));
    
  out.println("Le nom est : "+n);  
    out.println("<br>");
    
out.println("Adresse est : "+a);  
    out.println("<br>");
    
out.println("Le Solde est : "+s);  
    out.println("<br>");
    




%>

    
