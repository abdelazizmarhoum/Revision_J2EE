import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ajouter", urlPatterns = {"/ajouter"})
public class ajouter extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        String c_str = request.getParameter("c");
        if (c_str == null) {
            // Affichage Formulaire
            out.println("<!DOCTYPE html><html><body><center><h1>Ajout Client</h1>");
            out.println("<form action='ajouter' method='post'>");
            out.println("Code <input type='text' name='c'><br><br>");
            out.println("Nom <input type='text' name='n'><br><br>");
            out.println("Solde <input type='text' name='s'><br><br>");
            out.println("<input type='submit' value='Ajouter'>");
            out.println("</form><br><a href='lister'>Retour</a></center></body></html>");
        } else {
            // Traitement Insertion
            int c = Integer.parseInt(c_str);
            String n = request.getParameter("n");
            float s = Float.parseFloat(request.getParameter("s"));
            try {
                Class.forName("oracle.jdbc.driver.OracleDriver");
                Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "lpgl", "marah");
                Statement st = con.createStatement();
                st.executeUpdate("insert into client values(" + c + ",'" + n + "'," + s + ")");
                con.close();
                response.sendRedirect("lister");
            } catch (Exception e) {
                out.println("err d'ajout");
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }
}
