package com.myproject.tests.testng.T_12_webtables_utilities_javafaker;

public class Singleton {
    private static String word;
    public static String getWord() {
        if(word==null){
            System.out.println("First time call. Word object is null.");
            System.out.println("Assigning value to it now.");
            word="something";
        }else{
            System.out.println("Word already has a value.");
        }
        return word;
    }
}
