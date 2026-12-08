package com.Arrays.TicTacToeGame;


import java.util.Scanner;

public class TestTicTocToe {

    static char[][] board = new char[3][3];
    static char player = 'X';
    static Scanner s = new Scanner(System.in);

    public static void main(String[] args) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }

        System.out.println("Start Game!!!!!!!!!!!!");

        while (true) {

            printBoard();

            System.out.println(player + "'s Turn!!!!!");

            System.out.println("Please choose row(0-2)");
            int row = s.nextInt();

            System.out.println("Please choose col(0-2)");
            int col = s.nextInt();

            System.out.println("(" + row + "," + col + ")");

            if (row < 0 || row > 2 || col < 0 || col > 2
                    || board[row][col] != ' ') {

                System.out.println("Invalid move");
                continue;
            }

            board[row][col] = player;

            if (checkWinner()) {
                System.out.println(player + " is Winner!!!!");
                printBoard();
                break;
            }

            if (isBoardFull()) {
                System.out.println("Match Draw!!!!");
                printBoard();
                break;
            }

            player = (player == 'X') ? 'O' : 'X';
        }
    }

    static void printBoard() {
        System.out.println("-------------");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("| " + board[i][j] + " ");
            }
            System.out.println("|");
            System.out.println("-------------");
        }
    }

    static boolean checkWinner() {

        // Rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player &&
                board[i][1] == player &&
                board[i][2] == player) {
                return true;
            }
        }

        // Columns
        for (int i = 0; i < 3; i++) {
            if (board[0][i] == player &&
                board[1][i] == player &&
                board[2][i] == player) {
                return true;
            }
        }

        // Diagonals
        if (board[0][0] == player &&
            board[1][1] == player &&
            board[2][2] == player) {
            return true;
        }

        if (board[0][2] == player &&
            board[1][1] == player &&
            board[2][0] == player) {
            return true;
        }

        return false;
    }

    static boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}
