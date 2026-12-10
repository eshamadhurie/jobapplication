import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

@WebServlet("/register")
public class Registration extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public Registration() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String qualification = request.getParameter("qualification");
        String experience = request.getParameter("experience");
        String position = request.getParameter("position");
        String gender = request.getParameter("gender");

        Connection con = null;
        Statement s = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/jobdb",
                    "root",
                    "esha"
            );

            s = con.createStatement();

            int result = s.executeUpdate(
                "insert into job_applications " +
                "(name, phone, email, qualification, experience, position, gender) " +
                "values('" + name + "','" + phone + "','" + email + "','" +
                qualification + "','" + experience + "','" + position + "','" +
                gender + "')"
            );

            out.println("<html><body bgcolor='wheat'><center><h1>");

            if (result != 0) {
                out.println(name + " you are successfully registered for the job");
            } else {
                out.println(name + " you are unable to register, please fill the form correctly");
            }

            out.println("</h1></center></body></html>");

            s.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}

