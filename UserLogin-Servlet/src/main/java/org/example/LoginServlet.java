package org.example;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebInitParam;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(
        description = "Login Servlet Testing",
        urlPatterns = {"/login"},
        initParams = {
                @WebInitParam(name = "user", value = "Ashutosh"),
                @WebInitParam(name = "password", value =  "Mishra0@")
        }
)
public class LoginServlet extends HttpServlet {

    private static final String NAME_REGEX = "^[A-Z][a-zA-Z]{2,}$";

    private static final String PASSWORD_REGEX =
            "^(?=.*[A-Z])(?=.*\\d)(?=(?:[^!@#$%^&*]*[!@#$%^&*]){1}[^!@#$%^&*]*$).{8,}$";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.getWriter().print("Welcome back!! Please login");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String user = req.getParameter("user");
        String password = req.getParameter("password");

        String usedId = getServletConfig().getInitParameter("user");
        String passwordId = getServletConfig().getInitParameter("password");

        if (user == null || !user.matches(NAME_REGEX)) {
            resp.getWriter().print("Invalid Name: Must start with capital letter and be at least 3 characters long");
        }
        else if (password == null || !password.matches(PASSWORD_REGEX)) {
            resp.getWriter().print("Invalid Password: Must be atleast 8 character long with atleast 1 upper case character, on numeric character and exactly one special character.");
        }
        else if (usedId.equals(user) && passwordId.equals(password))
        {
            resp.getWriter().print("Login Successful!!");
        }
        else
        {
            resp.getWriter().print("Login Failed!! Invalid credentials");
        }
    }
}
