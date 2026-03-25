import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class TotalStudents extends HttpServlet {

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

            int count = 0;

            out.println("<html><body>");
            out.println("<h2>All Students Data</h2>");

            out.println("<table border=1>");
            out.println("<tr>");
            out.println("<th>ID</th><th>Name</th>");
            out.println("<th>Computer</th><th>English</th><th>Science</th>");
            out.println("<th>Math</th><th>Art</th><th>Hindi</th>");
            out.println("<th>Total</th><th>Percentage</th>");
            out.println("</tr>");

            while (rs.next()) {

                int comp = rs.getInt(3);
                int eng  = rs.getInt(4);
                int sci  = rs.getInt(5);
                int math = rs.getInt(6);
                int art  = rs.getInt(7);
                int hin  = rs.getInt(8);

                int total = comp + eng + sci + math + art + hin;
                double per = (total * 100.0) / 600;

                count++;

                out.println("<tr>");
                out.println("<td>" + rs.getInt(1) + "</td>");
                out.println("<td>" + rs.getString(2) + "</td>");
                out.println("<td>" + comp + "</td>");
                out.println("<td>" + eng + "</td>");
                out.println("<td>" + sci + "</td>");
                out.println("<td>" + math + "</td>");
                out.println("<td>" + art + "</td>");
                out.println("<td>" + hin + "</td>");
                out.println("<td>" + total + "</td>");
                out.println("<td>" + per + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");

            out.println("<h3>Total Students: " + count + "</h3>");

            out.println("<br><a href='index.html'>Back</a>");
            out.println("</body></html>");

        } catch (Exception e) {
            out.println(e);
        }
    }
}