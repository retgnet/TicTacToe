package com.maximov;


import java.util.EnumMap;
import java.util.Scanner;


public class Main {

    static char CROSS = 'X';
    static char ZERO = 'O';
    static char EMPTY = ' ';

    public static void main(String[] args) {

        char[][] data = {{EMPTY, EMPTY, EMPTY}, {EMPTY, EMPTY, EMPTY}, {EMPTY, EMPTY, EMPTY}};

        Scanner scanner = new Scanner(System.in);


        char symbol = CROSS;
        for (int i = 0; i < 9; i++) {
            boolean inputCorrect = false;
            printData(data);
            do {

                System.out.println("Строка: ");
                int y = scanner.nextInt();
                System.out.println("Столбец: ");
                int x = scanner.nextInt();
                if (data[x][y] == EMPTY) {
                    inputCorrect = true;
                    data[x][y] = symbol;
                } else {
                    System.out.println("Неправильный ввод");
                }
            } while (!inputCorrect);

            if (isWin(data)) {
                System.out.println(symbol + " Выиграл");
                printData(data);
                break;
            }

            if (symbol == CROSS) {
                symbol = 'O';
            } else {
                symbol = CROSS;
            }
        }

        System.out.println("Игра окончена!");

    }

    public static boolean isWin(char[][] data) {
        for (char[] datum : data) {
            if (datum[0] == datum[1] && datum[1] == datum[2] && datum[0] != EMPTY) return true;
        }

        for (int i = 0; i < data.length; i++) {
            if (data[0][i] == data[1][i] && data[1][i] == data[2][i] && data[0][i] != EMPTY) return true;
        }

        if (data[0][0] == data[1][1] && data[1][1] == data[2][2] && data[0][0] != EMPTY) return true;
        if (data[0][2] == data[1][1] && data[1][1] == data[2][0] && data[0][2] != EMPTY) return true;


        return false;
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