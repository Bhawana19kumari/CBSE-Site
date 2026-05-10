import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import java.io.*;

public class Delete extends HttpServlet{
	public void service(HttpServletRequest req, HttpServletResponse res)throws ServletException, IOException{
		res.setContentType("text/html");
		PrintWriter out = res.getWriter();
		
		try{
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection c = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","sachin","sachin");
			Statement s  = c.createStatement();
			ResultSet rs = s.executeQuery("delete from STUDENT where id='"+id+"'");
			if(rs.next()){
				out.println("Record deleted successfully");
				out.println("<a href=index.html style=color: royalblue; font-size: 25px;margin-top: 50px;>Back to Main Page</a>");
			}else{
				out.println("Record not found");
			}
		}catch(Exception e){
			out.println(e);
		}
		
		out.println("</body></html>");
	}
}