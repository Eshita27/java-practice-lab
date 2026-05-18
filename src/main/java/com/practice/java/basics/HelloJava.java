package com.practice.java.basics;

public class HelloJava {

    public String getWelcomeMessage() {
        return "Java Practice Repo is LIVE 🚀";
    }

    public static void main(String[] args) {
        HelloJava helloJava = new HelloJava();
        System.out.println(helloJava.getWelcomeMessage());
    }
}