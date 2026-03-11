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

@WebServlet(name = "lister", urlPatterns = {"/lister"})
public class lister extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html><head><title>Liste des Clients</title></head><body>");
            out.println("<center><h1>Liste des Clients (Ultra-Direct)</h1><table border='2'>");
            out.println("<tr><td>Code</td><td>Nom</td><td>Solde</td><td colspan='2'>Actions</td></tr>");

            try {
                Class.forName("oracle.jdbc.driver.OracleDriver");
                Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "lpgl", "marah");
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("select * from client order by code");
                while (rs.next()) {
                    int c = rs.getInt("code");
                    out.println("<tr>");
                    out.println("<td>" + c + "</td>");
                    out.println("<td>" + rs.getString("nom") + "</td>");
                    out.println("<td>" + rs.getFloat("solde") + "</td>");
                    out.println("<td><a href='modifier?c=" + c + "'>Modifier</a></td>");
                    out.println("<td><a href='supprimer?c=" + c + "'>Supprimer</a></td>");
                    out.println("</tr>");
                }
                con.close();
            } catch (ClassNotFoundException e) {
                out.println("err pilote");
            } catch (SQLException ee) {
                out.println("err connexion");
            }

            out.println("</table><br><br><a href='ajouter'>Ajouter un nouveau client</a></center></body></html>");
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
