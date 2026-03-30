package com.moviequest;

import org.junit.Test;

import static org.junit.Assert.*;

public class GameLogicTest {

    @Test
    public void testLoseStart(){

        String result=
                GameLogic.checkAnswer(1,"Нет");

        assertEquals("lose",result);

    }

    @Test
    public void testWin(){

        String result=
                GameLogic.checkAnswer(2,"Нолан");

        assertEquals("win",result);

    }

    @Test
    public void testLose(){

        String result=
                GameLogic.checkAnswer(3,"Сталлоне");

        assertEquals("lose",result);

    }

}
