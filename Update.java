import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;
public class Update extends HttpServlet{
	public void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
		res.setContentType("text/html");
		PrintWriter out = res.getWriter();
		out.println("<html><body>");
		String id = req.getParameter("Id");
		String hindi = req.getParameter("Hindi");
		try{
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection c = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","sachin","sachin");
			Statement s = c.createStatement();
			String query = "UPDATE student SET Name = '"+name+"', Computer = '"+comp+"', English = '"+eng+"', Physics = '"+phy+"', Chemistry = '"+che+"', Maths = '"+maths+"', Hindi = '"+hindi+"' WHERE Id = '"+id+"'";

			ResultSet rs = s.executeQuery(query);
			if(rs.next()){
				out.println("Record Updated Successfully");
			}else{
				out.println("Record not found ");
			}
		}catch(Exception e){out.println(e);}
		out.println("<br>"+"<a href=index.html style=color: royalblue; font-size: 25px;margin-top: 50px;>Back to Main Page</a>");
		out.println("</body></html>");
	}
}