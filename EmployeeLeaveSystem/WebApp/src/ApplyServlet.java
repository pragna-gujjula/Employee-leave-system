import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ApplyServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        int empId = Integer.parseInt(req.getParameter("empId"));
        String leaveType = req.getParameter("leaveType");
        LeaveService service = new LeaveService();
        service.applyLeave(empId, leaveType);
        res.getWriter().println("Applied");
    }
}
