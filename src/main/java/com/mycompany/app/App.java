package com.mycompany.app;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello Factorizer!");
        var factorizer = Factorizer.getInstance();
        factorizer.run(args);
    }
}
