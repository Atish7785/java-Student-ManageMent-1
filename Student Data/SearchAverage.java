import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class SearchAverage extends HttpServlet {

    public void service(HttpServletRequest req, HttpServletResponse res)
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

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            out.println("<h2>All Students Details</h2>");
            out.println("<table border=1>");
            out.println("<tr><th>ID</th><th>Name</th><th>Total</th><th>Average</th></tr>");

            while (rs.next()) {
                int total = rs.getInt(3) + rs.getInt(4) + rs.getInt(5)
                        + rs.getInt(6) + rs.getInt(7) + rs.getInt(8);

                double avg = total / 6.0;

                out.println("<tr>");
                out.println("<td>" + rs.getInt(1) + "</td>");
                out.println("<td>" + rs.getString(2) + "</td>");
                out.println("<td>" + total + "</td>");
                out.println("<td>" + avg + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");

        } catch (Exception e) {
            out.println(e);
        }
    }
}