import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class SaveStudent extends HttpServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {
              res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        try {


            ServletContext ctx = getServletContext();

           String driver=ctx.getInitParameter("driver");
		String url=ctx.getInitParameter("url");
		String user=ctx.getInitParameter("user");
		String pass=ctx.getInitParameter("pass");
		
          
            ServletConfig config = getServletConfig();
            String query = config.getInitParameter("query");

            Class.forName(driver);
            Connection con = DriverManager.getConnection(url, user, pass);

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, Integer.parseInt(req.getParameter("id")));
            ps.setString(2, req.getParameter("name"));
            ps.setInt(3, Integer.parseInt(req.getParameter("computer")));
            ps.setInt(4, Integer.parseInt(req.getParameter("english")));
            ps.setInt(5, Integer.parseInt(req.getParameter("science")));
            ps.setInt(6, Integer.parseInt(req.getParameter("math")));
            ps.setInt(7, Integer.parseInt(req.getParameter("art")));
            ps.setInt(8, Integer.parseInt(req.getParameter("hindi")));

            ps.executeUpdate();

            out.println("<h2>Data Inserted Successfully</h2>");

        } catch (Exception e) {
            out.println(e);
        }
    }
}