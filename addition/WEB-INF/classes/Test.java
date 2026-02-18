import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Test extends HttpServlet{
	public void doPost(HttpServletRequest request, HttpServletResponse response)throws
		ServletException, IOException{
			response.setContentType("text/html");
			PrintWriter out = response.getWriter();
			String num1 = request.getParameter("n1");
			String num2 = request.getParameter("n2");
			if((num1.equals(""))||(num2.equals(""))){
				ServletContext ctx = getServletContext();
				RequestDispatcher rdx = ctx.getRequestDispatcher("/index.html");
				rdx.include(request,response);
				out.println("<center>Field can't be empty");
				return;
			}
			try{
				double sum = Double.parseDouble("n1")+Double.parseDouble("n2");
				out.println("Field can't be empty");
			}
			catch(NumberFormatException nfe){
				//ServletContext ctx = getServletContext();
				//RequestDispatcher rdx = ctx.getRequestDispatcher("/index.html");
				//rdx.inclue(request,response);
				out.println("<center>Exception is::"+nfe);
				//return;
			}

		}
}