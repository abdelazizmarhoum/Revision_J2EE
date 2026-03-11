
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

@WebServlet(name = "gestion", urlPatterns = {"/gestion"})
public class gestion extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        String op = request.getParameter("op");
        if (op == null) op = "liste";

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "lpgl", "marah");
            Statement st = con.createStatement();

            switch (op) {
                case "liste":
                    out.println("<html><body><center>");
                    out.println("<div style='background:#f0f0f0; padding:10px; margin-bottom:20px;'>");
                    out.println("Navigation: <b>Standard Mode</b> | <a href='direct'>Dashboard Mode</a>");
                    out.println("</div>");
                    out.println("<h1>Gestion des Clients (Single Servlet)</h1><table border='2'>");
                    out.println("<tr><td>Code</td><td>Nom</td><td>Solde</td><td colspan='2'>Actions</td></tr>");
                    ResultSet rs = st.executeQuery("select * from client order by code");
                    while (rs.next()) {
                        int c = rs.getInt("code");
                        out.println("<tr><td>" + c + "</td><td>" + rs.getString("nom") + "</td><td>" + rs.getFloat("solde") + "</td>");
                        out.println("<td><a href='gestion?op=saisie_modif&c=" + c + "'>Modifier</a></td>");
                        out.println("<td><a href='gestion?op=suppr&c=" + c + "'>Supprimer</a></td></tr>");
                    }
                    out.println("</table><br><a href='gestion?op=saisie_ajout'>Ajouter un Client</a></center></body></html>");
                    break;

                case "saisie_ajout":
                    out.println("<html><body><center><h1>Nouveau Client</h1><form action='gestion?op=insert' method='post'>");
                    out.println("Code <input type='text' name='c'><br><br>");
                    out.println("Nom <input type='text' name='n'><br><br>");
                    out.println("Solde <input type='text' name='s'><br><br>");
                    out.println("<input type='submit' value='Ajouter'></form><br><a href='gestion'>Retour</a></center></body></html>");
                    break;

                case "insert":
                    int c_add = Integer.parseInt(request.getParameter("c"));
                    String n_add = request.getParameter("n");
                    float s_add = Float.parseFloat(request.getParameter("s"));
                    st.executeUpdate("insert into client values(" + c_add + ",'" + n_add + "'," + s_add + ")");
                    response.sendRedirect("gestion");
                    break;

                case "suppr":
                    int c_del = Integer.parseInt(request.getParameter("c"));
                    st.executeUpdate("delete from client where code=" + c_del);
                    response.sendRedirect("gestion");
                    break;

                case "saisie_modif":
                    int c_edit = Integer.parseInt(request.getParameter("c"));
                    ResultSet rs2 = st.executeQuery("select * from client where code=" + c_edit);
                    if (rs2.next()) {
                        out.println("<html><body><center><h1>Modifier Client</h1><form action='gestion?op=update' method='post'>");
                        out.println("Code <input type='text' name='c' value='" + c_edit + "' readonly><br><br>");
                        out.println("Nom <input type='text' name='n' value='" + rs2.getString("nom") + "'><br><br>");
                        out.println("Solde <input type='text' name='s' value='" + rs2.getFloat("solde") + "'><br><br>");
                        out.println("<input type='submit' value='Mettre à jour'></form><br><a href='gestion'>Retour</a></center></body></html>");
                    }
                    break;

                case "update":
                    int c_up = Integer.parseInt(request.getParameter("c"));
                    String n_up = request.getParameter("n");
                    float s_up = Float.parseFloat(request.getParameter("s"));
                    st.executeUpdate("update client set nom='" + n_up + "', solde=" + s_up + " where code=" + c_up);
                    response.sendRedirect("gestion");
                    break;
            }
            con.close();
        } catch (Exception e) {
            out.println("err : " + e.getMessage());
        }
    }

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { processRequest(req, resp); }
    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { processRequest(req, resp); }
}
