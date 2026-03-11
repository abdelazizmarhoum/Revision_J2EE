
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "direct", urlPatterns = {"/direct"})
public class direct extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String act = request.getParameter("act"); // operation: add, del, up
        String edit_id = request.getParameter("edit_id"); // for filling the form

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "lpgl", "marah");
            Statement st = con.createStatement();

            // 1. HANDLE DATABASE ACTIONS FIRST
            if ("add".equals(act)) {
                int c = Integer.parseInt(request.getParameter("c"));
                String n = request.getParameter("n");
                float s = Float.parseFloat(request.getParameter("s"));
                st.executeUpdate("insert into client values(" + c + ",'" + n + "'," + s + ")");
            } else if ("del".equals(act)) {
                int c = Integer.parseInt(request.getParameter("c"));
                st.executeUpdate("delete from client where code=" + c);
            } else if ("up".equals(act)) {
                int c = Integer.parseInt(request.getParameter("c"));
                String n = request.getParameter("n");
                float s = Float.parseFloat(request.getParameter("s"));
                st.executeUpdate("update client set nom='" + n + "', solde=" + s + " where code=" + c);
            }

            // 2. FETCH DATA FOR FORM (IF IN EDIT MODE)
            String form_c = "", form_n = "", form_s = "";
            String btn_val = "Ajouter";
            String hidden_act = "add";
            boolean is_readonly = false;

            if (edit_id != null) {
                ResultSet rs_edit = st.executeQuery("select * from client where code=" + edit_id);
                if (rs_edit.next()) {
                    form_c = rs_edit.getString("code");
                    form_n = rs_edit.getString("nom");
                    form_s = rs_edit.getString("solde");
                    btn_val = "Mettre à jour";
                    hidden_act = "up";
                    is_readonly = true;
                }
            }

            // 3. GENERATE THE UNIFIED HTML PAGE
            out.println("<html><body><center>");
            out.println("<div style='background:#f0f0f0; padding:10px; margin-bottom:20px;'>");
            out.println("Navigation: <a href='gestion'>Standard Mode</a> | <b>Dashboard Mode</b>");
            out.println("</div>");
            out.println("<h1>Tableau de Bord Clients</h1>");

            // --- THE FORM ---
            out.println("<fieldset style='width:300px;'><legend><b>Formulaire</b></legend>");
            out.println("<form action='direct' method='post'>");
            out.println("<input type='hidden' name='act' value='" + hidden_act + "'>");
            out.println("Code: <input type='text' name='c' value='" + form_c + "' " + (is_readonly ? "readonly" : "") + "><br><br>");
            out.println("Nom: <input type='text' name='n' value='" + form_n + "'><br><br>");
            out.println("Solde: <input type='text' name='s' value='" + form_s + "'><br><br>");
            out.println("<input type='submit' value='" + btn_val + "'>");
            if (edit_id != null) out.println(" <a href='direct'>Annuler</a>");
            out.println("</form></fieldset><br><br>");

            // --- THE TABLE ---
            out.println("<table border='2' width='60%'>");
            out.println("<tr bgcolor='#cccccc'><td>Code</td><td>Nom</td><td>Solde</td><td colspan='2'>Actions</td></tr>");
            ResultSet rs = st.executeQuery("select * from client order by code");
            while (rs.next()) {
                int c = rs.getInt("code");
                out.println("<tr>");
                out.println("<td>" + c + "</td>");
                out.println("<td>" + rs.getString("nom") + "</td>");
                out.println("<td>" + rs.getFloat("solde") + "</td>");
                out.println("<td><a href='direct?edit_id=" + c + "'>Modifier</a></td>");
                out.println("<td><a href='direct?act=del&c=" + c + "'>Supprimer</a></td>");
                out.println("</tr>");
            }
            out.println("</table>");

            out.println("</center></body></html>");
            con.close();
        } catch (Exception e) {
            out.println("err : " + e.getMessage());
        }
    }

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { processRequest(req, resp); }
    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { processRequest(req, resp); }
}
