import javax.servlet.http.*;
import javax.servlet.*;
import java.io.*;
import java.sql.*;

public class SendRedirect extends HttpServlet
{
	public void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException,ServletException
	{
		res.setContentType("text/html");
		PrintWriter out=res.getWriter();
		String name=req.getParameter("name");
		String password=req.getParameter("password");
		try
		{
			ServletContext ctx= getServletContext();
			String driver = ctx.getInitParameter("driver");
            String url = ctx.getInitParameter("url");
            String user = ctx.getInitParameter("user");
            String pass = ctx.getInitParameter("pass");
			
			ServletConfig config = getServletConfig();
            String query = config.getInitParameter("query");
			Class.forName(driver);
            Connection con = DriverManager.getConnection(url, user, pass);
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1,name);
			ps.setString(2,password);
			ResultSet rs=ps.executeQuery();
			
			if(rs.next())
			{
				res.sendRedirect("login.html");
			//res.sendRedirect("Wel");
			//res.sendRedirect("http://google.com");
			//res.sendRedirect("http://localhost:9091/");
			}else{
				res.sendRedirect("err");
			}
		}catch(Exception e){out.println("e");}
	}
}
			
		     