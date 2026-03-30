package com.moviequest;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(value = "/restart")
public class RestartServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws IOException {

        HttpSession session =
                req.getSession();

        session.removeAttribute("step");
        session.removeAttribute("question");
        session.removeAttribute("result");

        resp.sendRedirect("init");

    }

}
