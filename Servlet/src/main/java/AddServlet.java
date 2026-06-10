import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/add")
public class AddServlet extends HttpServlet {
    //init,service,destroy
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException
    {
        int a = Integer.parseInt(req.getParameter("a"));
        int b = Integer.parseInt(req.getParameter("b"));
        System.out.println(a+b);
        PrintWriter out = res.getWriter();
        out.println(a+b);
        res.sendRedirect("/square");
       // RequestDispatcher rd = req.getRequestDispatcher("/square");
        //rd.include(req,res);
    }

    public void doPost()
    {

    }

}
