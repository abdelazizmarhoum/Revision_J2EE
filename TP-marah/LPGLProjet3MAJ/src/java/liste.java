/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.sql.*;

/**
 *
 * @author HP 1030 G7
 */
@WebServlet(urlPatterns = {"/liste"})
public class liste extends HttpServlet {
    public static int mat;

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet liste</title>");            
            out.println("</head>");
            out.println("<body>");
             out.println("<center>");
            out.println("<h1>Liste des employes</h1>");
            out.println("<table border ='2'>");
            out.println("<tr>");
            out.println("<td>");
            out.println("Matricule");
            out.println("</td>");
            
            out.println("<td>");
            out.println("Nom");
            out.println("</td>");
            
            out.println("<td>");
            out.println("Salaire");
            out.println("</td>");
            
            out.println("<td>");
            out.println("Action 1");
            out.println("</td>");
            
            out.println("<td>");
            out.println("Action 2");
            out.println("</td>");
            out.println("</tr>");
            
            try
            {
                
                Class.forName("oracle.jdbc.driver.OracleDriver");
                Connection con=null;
                con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","lpgl","marah");
                Statement s1 = con.createStatement();
                String req="select * from employe";
                ResultSet res=s1.executeQuery(req);
                while(res.next())
                {
                    mat=res.getInt("mat");
                    
                    out.println("<tr>");
            out.println("<td>");
            out.println(""+res.getInt("mat"));
            out.println("</td>");
            
            out.println("<td>");
            out.println(""+res.getString("no"));
            out.println("</td>");
            
            out.println("<td>");
            out.println(""+res.getFloat("sal"));
            out.println("</td>");
            
            out.println("<td>");
            out.println("<a href='update?mat="+mat+"'>Modification</a>");
            out.println("</td>");
            
            out.println("<td>");
             out.println("<a href='delete?mat="+mat+"'>Suppression</a>");
            out.println("</td>");
            out.println("</tr>");
                    
                    
                    
                }
            
            }
            
            catch(ClassNotFoundException e)
            {
                out.println("err de pilote");
            }
            
            catch(SQLException ee)
            {
                out.println("err de connexion");
            }
            
            out.println("</table>");
            out.println("</center>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
