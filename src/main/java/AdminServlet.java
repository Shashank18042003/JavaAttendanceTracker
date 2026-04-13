import java.io.IOException;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.sql.rowset.JdbcRowSet;

import com.myjars.MyJdbcRowSet;

public class AdminServlet extends HttpServlet {
	public void service(HttpServletRequest request, HttpServletResponse response) throws IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		JdbcRowSet jdbcRowSet = MyJdbcRowSet.MyJdbcRowSet();
		try {
			jdbcRowSet.setCommand("SELECT username FROM adminlogin WHERE username=? AND password=?");
			jdbcRowSet.setString(1, username);
			jdbcRowSet.setString(2, password);
			jdbcRowSet.execute();
			
			if(jdbcRowSet.next()) {
				response.sendRedirect("admindashboard.html");
			}else {
				response.sendRedirect("errorlogin.html");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
}
