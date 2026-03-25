import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class DeleteStudent extends HttpServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
             res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        try {
            ServletContext ctx = getServletContext();
            String driver = ctx.getInitParameter("driver");
            String url = ctx.getInitParameter("url");
            String user = ctx.getInitParameter("user");
            String pass = ctx.getInitParameter("pass");

            ServletConfig config = getServletConfig();
            String query = config.getInitParameter("query");

            Class.forName(driver);
            Connection con = DriverManager.getConnection(url, user, pass);

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, Integer.parseInt(req.getParameter("id")));
            ps.executeUpdate();

            out.println("<h2>Deleted Successfully</h2>");

        } catch (Exception e) {
            out.println(e);
        }
    }
}