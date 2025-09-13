package com.maximov;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Table table = new Table(Table.getCROSS());

        for (int i = 0; i < 9; i++) {

            printData(table);
            boolean inputCorrect;
            do {

                System.out.println("Строка: ");
                int y = scanner.nextInt();
                System.out.println("Столбец: ");
                int x = scanner.nextInt();

                inputCorrect = table.move(y, x);
                if (!inputCorrect) {
                    System.out.println("Неправильный ввод");
                }
            } while (!inputCorrect);

            if (table.isWin()) {
                System.out.println(table.getPreviousSymbol() + " Выиграл");
                printData(table);
                break;
            }
            if(table.Draw()){
                System.out.println("Ничья!");
                printData(table);
            }

        }

        System.out.println("Игра окончена!");

    }


    public static void printData(Table table) {

        System.out.print("   ");
        for (int j = 0; j < table.getData().length; j++) {
            System.out.print("  " + j + "  ");
        }
        System.out.println();

        for (int i = 0; i < table.getData().length; i++) {
            System.out.println("    -------------");
            System.out.print(" " + i);
            for (int j = 0; j < table.getData()[1].length; j++) {
                System.out.print(" | " + table.getData()[i][j] + " ");
            }
            System.out.println("|");
        }
        System.out.println("    -------------");
    }
}