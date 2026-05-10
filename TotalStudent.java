import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import java.io.*;

public class TotalStudent extends HttpServlet{
	public void service(HttpServletRequest req, HttpServletResponse res)throws ServletException, IOException{
		res.setContentType("text/html");
		try{
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection c = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","sachin","sachin");
			Statement s  = c.createStatement();
			ResultSet rs = s.executeQuery("select * from STUDENT");
			out.println("Student Id"+"\t"+"Name"+"\t"+"Computer"+"\t"+"English"+"\t"+"Physics"+"\t"+"Chemistry"+"\t"+"Maths"+"\t"+"\t"+"Hindi"+"<br>");
			while(rs.next()){
				out.println(rs.getString(1)+" \t"+rs.getString(2)+"\t "+rs.getString(3)+"\t\t"+rs.getString(4)+"\t\t"+rs.getString(5)+"\t\t"+rs.getString(6)+"\t\t"+rs.getString(7)+"\t\t"+rs.getString(8)+"<br>");
			}
		}catch(Exception e){
			out.println(e);
		}
		out.println("<a href=index.html style=color: royalblue; font-size: 25px;margin-top: 50px;>Back to Main Page</a>");
		out.println("</body></html>");
		
	}
}