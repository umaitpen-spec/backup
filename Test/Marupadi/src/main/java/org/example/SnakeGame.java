package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class SnakeGame {
    public static void main(String[] args) {
        System.out.println("Hello and welcome to Snake Game!");
        System.out.print("Enter the board size:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Snake snake = new Snake(n);
    }
}