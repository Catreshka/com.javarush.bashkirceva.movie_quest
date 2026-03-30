package com.moviequest;

public class GameLogic {

    public static Question getQuestion(int step) {

        switch (step) {

            case 1:
                return new Question(
                        "Какой жанр выберешь?",
                        "Фантастика",
                        "Боевик"
                );

            case 2:
                return new Question(
                        "Кто режиссер Интерстеллар?",
                        "Нолан",
                        "Спилберг"
                );

            case 3:
                return new Question(
                        "Кто сыграл Терминатора?",
                        "Шварценеггер",
                        "Сталлоне"
                );
        }

        return null;
    }

    public static String checkAnswer(int step, String answer) {

        if (step == 1 && answer.equals("Нет")) {
            return "lose";
        }

        if (step == 2) {

            if (answer.equals("Нолан"))
                return "win";

            return "lose";
        }

        if (step == 3) {

            if (answer.equals("Шварценеггер"))
                return "win";

            return "lose";
        }

        return "next";
    }

}
