package com.maximov;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        char[][] data = {{' ', ' ', ' '}, {' ', ' ', ' '}, {' ', ' ', ' '}};

        Scanner scanner = new Scanner(System.in);
        char symbol = 'X';
        for (int i = 0; i < 9; i++) {
            boolean inputCorrect = false;
            printData(data);
            do {

                System.out.println("Строка: ");
                int y = scanner.nextInt();
                System.out.println("Столбец: ");
                int x = scanner.nextInt();
                if (data[x][y] == ' ') {
                    inputCorrect = true;
                    data[x][y] = symbol;
                } else {
                    System.out.println("Неправильный ввод");
                }
            } while (!inputCorrect);

            if (symbol == 'X') {
                symbol = 'O';
            } else {
                symbol = 'X';
            }
        }

    }

    public static void printData(char[][] data) {

        System.out.print("   ");
        for (int j = 0; j < data.length; j++) {
            System.out.print("  " + j + "  ");
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.println("    -------------");
            System.out.print(" " + i);
            for (int j = 0; j < data[1].length; j++) {
                System.out.print(" | " + data[i][j] + " ");
            }
            System.out.println("|");
        }
        System.out.println("    -------------");
    }
}