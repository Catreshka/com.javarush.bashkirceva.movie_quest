package com.moviequest;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/game")
public class GameServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        Integer step =
                (Integer) session.getAttribute("step");

        if (step == null) {

            resp.sendRedirect("init");

            return;
        }

        req.setAttribute(
                "question",
                GameLogic.getQuestion(step)
        );
        req.setAttribute("currentStep", step);

        req.getRequestDispatcher("game.jsp")
                .forward(req, resp);
    }

}
