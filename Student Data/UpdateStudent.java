import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class UpdateStudent extends HttpServlet {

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

            ps.setString(1, req.getParameter("name"));
            ps.setInt(2, Integer.parseInt(req.getParameter("id")));

            ps.executeUpdate();

            out.println("<h2>Updated Successfully</h2>");

        } catch (Exception e) {
            out.println(e);
        }
    }
}