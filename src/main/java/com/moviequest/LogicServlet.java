package com.moviequest;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/logic")
public class LogicServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws IOException {

        resp.sendRedirect("init");
    }

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        HttpSession session =
                req.getSession();

        Integer step =
                (Integer) session.getAttribute("step");
        String stepParam =
                req.getParameter("step");

        if (stepParam != null) {
            step = Integer.parseInt(stepParam);
            session.setAttribute("step", step);
        }

        if (step == null) {

            resp.sendRedirect("init");

            return;
        }

        String answer =
                req.getParameter("answer");

        if (answer == null) {

            resp.sendRedirect("init");

            return;
        }

        // первый переход с welcome

        if (answer.equals("start")) {

            session.setAttribute("step", 1);
            resp.sendRedirect("game");

            return;
        }

        String result =
                GameLogic.checkAnswer(step, answer);

        if (result.equals("win") ||
                result.equals("lose")) {

            Integer games =
                    (Integer) session.getAttribute("games");

            if (games == null) {
                games = 0;
            }

            session.setAttribute("games", games + 1);
            session.setAttribute("result", result);

            resp.sendRedirect("result");

            return;
        }

        // переходы

        if (step == 1) {

            if (answer.equals("Фантастика"))
                step = 2;

            if (answer.equals("Боевик"))
                step = 3;
        }

        session.setAttribute("step", step);
        resp.sendRedirect("game");

    }

}
