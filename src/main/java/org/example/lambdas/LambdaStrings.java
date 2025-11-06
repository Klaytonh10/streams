package org.example.lambdas;

import java.util.ArrayList;
import java.util.List;

public class LambdaStrings {
    public static void main(String[] args) {

        List<String> strings = new ArrayList<>();

        strings.add("Start");
        strings.add("Yuh");
        strings.add("Nuh");
        strings.add("End");

        strings.forEach(s -> printString(s));

    }

    private static void printString(String s) {
        System.out.println(s);
    }
}
