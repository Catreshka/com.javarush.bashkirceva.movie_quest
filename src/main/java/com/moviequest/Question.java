package com.moviequest;

public class Question {

    private String text;
    private String option1;
    private String option2;

    public Question(String text,String option1,String option2){
        this.text=text;
        this.option1=option1;
        this.option2=option2;
    }

    public String getText(){
        return text;
    }

    public String getOption1(){
        return option1;
    }

    public String getOption2(){
        return option2;
    }

}
