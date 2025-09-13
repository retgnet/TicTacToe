package com.maximov;

public class Table {
    private static char CROSS = 'X';
    private static char ZERO = 'O';
    private static char EMPTY = ' ';
    char[][] data = {{EMPTY, EMPTY, EMPTY}, {EMPTY, EMPTY, EMPTY}, {EMPTY, EMPTY, EMPTY}};

    private char currentSymbol;

    public Table(char symbol) {
        currentSymbol = symbol;
    }

    public char[][] getData() {
        return data;
    }

    public static char getCROSS() {
        return CROSS;
    }

    public static char getZERO() {
        return ZERO;
    }

    public static char getEMPTY() {
        return EMPTY;
    }

    public char getCurrentSymbol() {
        return currentSymbol;
    }
    public char getPreviousSymbol() {
        return currentSymbol == CROSS ? ZERO : CROSS;
    }

    public boolean move(int y, int x){
        boolean res;
        if (data[x][y] == EMPTY) {
            data[x][y] = currentSymbol;
            res =  true;
        } else {
            res =  false;
        }

        if (currentSymbol == CROSS) {
            currentSymbol = 'O';
        } else {
            currentSymbol = CROSS;
        }
        return res;
    }

    public boolean isWin() {
        return checkColumns() || checkRows() || checkDiagonals();
    }

    public boolean Draw(){
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[1].length; j++) {
                if(data[i][j] == EMPTY){
                    return false;
                }
            }
        }
        return true;
    }

    private boolean checkRows(){
        for (char[] datum : data) {
            if (datum[0] == datum[1] && datum[1] == datum[2] && datum[0] != EMPTY) return true;
        }
        return false;
    }
    private boolean checkColumns(){
        for (int i = 0; i < data.length; i++) {
            if (data[0][i] == data[1][i] && data[1][i] == data[2][i] && data[0][i] != EMPTY) return true;
        }
        return false;
    }
    private boolean checkDiagonals(){
        if (data[0][0] == data[1][1] && data[1][1] == data[2][2] && data[0][0] != EMPTY) return true;
        if (data[0][2] == data[1][1] && data[1][1] == data[2][0] && data[0][2] != EMPTY) return true;
        return false;
    }





}
