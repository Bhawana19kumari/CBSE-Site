import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import java.io.*;

public class Result extends HttpServlet{
	public void service(HttpServletRequest req,HttpServletResponse res)throws IOException,ServletException{
		res.setContentType("text/html");
		PrintWriter out = res.getWriter();
		out.println("<html><body>");
		String id = req.getParameter("id");
		double sum1 = 0;
		double sum2 = 0;
		double percentage = 0;
		double average = 0;
		try{
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection c = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","sachin","sachin");
			Statement s  = c.createStatement();
			ResultSet rs = s.executeQuery("select * from student where id='"+id+"'");
			
			if(rs.next()){
					out.println("Percentage :- "+percentage+"<br>");
				out.println("Average :- "+average+"<br>");
			}else{
				out.println("Record not found");
			}
		}catch(Exception e){
			out.println(e);
		}
		out.println("<br>"+"<a href=index.html style=color: royalblue; font-size: 25px;margin-top: 50px;>Back to Main Page</a>");
		out.println("</body></html>");
	}
}