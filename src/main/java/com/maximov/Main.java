package com.maximov;


public class Main {
    public static void main(String[] args) {

        char[][] data = {{'X',' ','O'},{' ','O',' '},{'X',' ',' '}};
        printData(data);
    }

    public static void printData(char[][] data){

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