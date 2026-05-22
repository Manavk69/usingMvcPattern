
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/Register")
public class Register extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
	String uname=request.getParameter("uname");
	String upass=request.getParameter("upass");
	String email=request.getParameter("email");
	String ucity=request.getParameter("ucity");
Model model=new Model();
	
	model.setUname(uname);
	model.setEmail(email);
	model.setUpass(upass);
	model.setUcity(ucity);
	
	HttpSession session=request.getSession();
	session.setAttribute("name",uname);
	int rowsAffected=model.register();
	if(rowsAffected==1) {
		response.sendRedirect("success.jsp");
	}else {
		response.sendRedirect("failed.jsp");
	}
			
	}
	
}
