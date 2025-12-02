import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        int empId = Integer.parseInt(req.getParameter("empId"));
        String password = req.getParameter("password");
        LeaveService service = new LeaveService();
        try {
            Employee emp = service.login(empId, password);
            if(emp!=null){
                req.setAttribute("name", emp.name);
                req.getRequestDispatcher("/WebContent/dashboard.html").forward(req, res);
            } else {
                res.getWriter().println("Login failed");
            }
        } catch(Exception e){ e.printStackTrace(); res.getWriter().println("Error"); }
    }
}
