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
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;

/**
 *
 * @author HP 1030 G7
 */
@WebServlet(urlPatterns = {"/serv1"})
public class serv1 extends HttpServlet {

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
        
        int m = Integer.parseInt(request.getParameter("m"));
        String n = request.getParameter("n");
        float s = Float.valueOf(request.getParameter("s"));
        
        //les etapes de connexion
        
        try
        {
            //chargeemnt du pilote
            
            Class.forName("oracle.jdbc.driver.OracleDriver");
            
            //url
            
            Connection con=null;
            con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","lpgl","marah");
            
            //espace memoire pour execution de la requete
            
            Statement s1 = con.createStatement();
            
            String req="insert into employe values("+m+",'"+n+"',"+s+")";
            
            int res=s1.executeUpdate(req);
            ServletContext ct = request.getServletContext();
            RequestDispatcher dis=ct.getRequestDispatcher("/index.html");
            dis.forward(request, response);
               
            
        }
        catch(ClassNotFoundException e1)
        {
            System.out.println("err: pilote");
        }
        
        catch(SQLException e2)
        {
            System.out.println("err : connexion ou de requete");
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
