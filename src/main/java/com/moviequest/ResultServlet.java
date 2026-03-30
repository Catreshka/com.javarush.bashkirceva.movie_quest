package com.moviequest;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/result")
public class ResultServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        String result =
                (String) session.getAttribute("result");

        if (result == null) {

            resp.sendRedirect("init");

            return;
        }

        req.getRequestDispatcher("result.jsp")
                .forward(req, resp);
    }

}
