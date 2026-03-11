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
@WebServlet(urlPatterns = {"/delete"})
public class delete extends HttpServlet {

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
       int mat=Integer.parseInt(request.getParameter("mat"));
        
        try (PrintWriter out = response.getWriter()) {
            
             try
            {
                
                Class.forName("oracle.jdbc.driver.OracleDriver");
                Connection con=null;
                con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","lpgl","marah");
                Statement s1 = con.createStatement();
                String req="select * from employe where mat="+mat;
                ResultSet res=s1.executeQuery(req);
                while(res.next())
                {
            
                    out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet update</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<form action='sup' method='post'>");
            out.println("<center>");
            out.println("<h1>Suppression</h1>");
            out.println("<p>");
            out.println("Nom");
            out.println(""+res.getString("no"));
            out.println("</p>");
            
            out.println("<p>");
            out.println("Salaire");
            out.println(""+res.getFloat("sal"));
            out.println("</p>");
            
            out.println("<p>");
          
            out.println("<input type='submit'  value='Suppression'>");
            out.println("</p>");
            
            
            out.println("</center>");
            out.println("</form>");
            out.println("</body>");
            out.println("</html>");
                    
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
