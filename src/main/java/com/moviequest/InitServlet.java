package com.moviequest;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/init")
public class InitServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        session.setAttribute("step", 1);
        session.removeAttribute("result");
        session.removeAttribute("question");

        req.getRequestDispatcher("index.jsp")
                .forward(req, resp);

    }

}
