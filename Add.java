import javax.servlet.http.*;
import javax.servlet.*;
import java.io.*;
import java.sql.*;
public class Add extends HttpServlet{
public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
	res.setContentType("text/html");
	
	try{
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection c = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","sachin","sachin");
		Statement s = c.createStatement();
		String query = "insert into student(id,name,computer,english,physics,chemistry,maths,hindi) values('"+id+"','"+name+"','"+computer+"','"+english+"','"+physics+"','"+chemistry+"','"+maths+"','"+hindi+"')";
		ResultSet rs=s.executeQuery(query);
		if(rs.next()){
			out.println("Student added successfully<br>");
			res.setHeader("Refresh","10;index.html");
			out.println("<br>Back to Home Page in 10 seconds ");
			// out.println("<a href=index.html style=color: royalblue; font-size: 25px;margin-top: 50px;>Back to Main Page</a>");
		}else
			out.println("Invalid data");
	}catch(Exception e){
		out.println(e);
	}    
	out.println("</body></html>");
}
}






