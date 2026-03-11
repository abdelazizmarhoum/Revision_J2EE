import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "modifier", urlPatterns = {"/modifier"})
public class modifier extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        int c = Integer.parseInt(request.getParameter("c"));
        String n = request.getParameter("n");
        String s_str = request.getParameter("s");

        if (s_str == null) {
            // Affichage Formulaire avec données existantes
            String nom_existant = "";
            float solde_existant = 0;
            try {
                Class.forName("oracle.jdbc.driver.OracleDriver");
                Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "lpgl", "marah");
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("select * from client where code=" + c);
                if (rs.next()) {
                    nom_existant = rs.getString("nom");
                    solde_existant = rs.getFloat("solde");
                }
                con.close();
            } catch (Exception e) { }
            
            out.println("<!DOCTYPE html><html><body><center><h1>Modification Client</h1>");
            out.println("<form action='modifier' method='post'>");
            out.println("Code <input type='text' name='c' value='" + c + "' readonly><br><br>");
            out.println("Nom <input type='text' name='n' value='" + nom_existant + "'><br><br>");
            out.println("Solde <input type='text' name='s' value='" + solde_existant + "'><br><br>");
            out.println("<input type='submit' value='Mettre à jour'>");
            out.println("</form><br><a href='lister'>Retour</a></center></body></html>");
        } else {
            // Traitement Mise à jour
            float s = Float.parseFloat(s_str);
            try {
                Class.forName("oracle.jdbc.driver.OracleDriver");
                Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "lpgl", "marah");
                Statement st = con.createStatement();
                st.executeUpdate("update client set nom='" + n + "', solde=" + s + " where code=" + c);
                con.close();
                response.sendRedirect("lister");
            } catch (Exception e) {
                out.println("err de modification");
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
