<%-- 
    Document   : saisie
    Created on : 26 févr. 2026, 14:25:36
    Author     : HP 1030 G7
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
    <center>
        <h1>Tesete</h1>
        <form action="affichage.jsp" method="post">

            <p>
                <label>Nom</label>
                <input type="text" name="n">
            </p>
             <p>
                <label>Adresse</label>
                <input type="text" name="a">
            </p>
            
             <p>
                <label>Solde</label>
                <input type="text" name="s">
            </p>
            
             <p>
                
                <input type="submit" value="Afiicher">
            </p>
        </form>
    </center>
        
    </body>
</html>
