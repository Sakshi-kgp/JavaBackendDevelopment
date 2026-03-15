package con.login.app;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
//login page
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    protected void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException, ServletException {
    	
       	String user=req.getParameter("username");
    	String pass=req.getParameter("password");
    	
    	
        res.setContentType("text/html");
         PrintWriter out=res.getWriter() ;
         if(user.equals("admin")&& pass.equals("admin123")) {
        	 RequestDispatcher rd=req.getRequestDispatcher("welcome.jsp");
        	 rd.forward(req, res);
         }
         else {
        	 out.println("<P style='color :red'>Invalid Credentials</p>");
         }
    	
    }
   
}
