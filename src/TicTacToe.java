import java.util.Scanner;

public class TicTacToe {

    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String board[][] = new String[ROWS][COLS];
    private static String player;
    private static int moveCount;
    private static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {

        // set playAgain = true
        // while playAgain
        //     call clearBoard()
        //     set player = "X"
        //     set moveCount = 0
        //     set gameOver = false
        //     while not gameOver
        //         call display()
        //         get rowMove, colMove (1-3) from user
        //         set rowMove = rowMove - 1
        //         set colMove = colMove - 1
        //         while not isValidMove(rowMove, colMove)
        //             print "space taken, try again"
        //             get rowMove, colMove (1-3) from user
        //             set rowMove = rowMove - 1
        //             set colMove = colMove - 1
        //         set board[rowMove][colMove] = player
        //         set moveCount = moveCount + 1
        //         if moveCount >= 5
        //             if isWin(player)
        //                 call display()
        //                 print player + " wins"
        //                 set gameOver = true
        //             else if isTie()
        //                 call display()
        //                 print "tie game"
        //                 set gameOver = true
        //         if not gameOver
        //             if player == "X"
        //                 set player = "O"
        //             else
        //                 set player = "X"
        //     get playAgain from user (Y/N)
        // print "thanks for playing"

        boolean playAgain = true;

        while (playAgain) {
            clearBoard();
            player = "X";
            moveCount = 0;
            boolean gameOver = false;

            while (!gameOver) {
                display();

                int rowMove = SafeInput.getRangedInt(in, "Enter row (1-3) for player " + player, 1, ROWS);
                int colMove = SafeInput.getRangedInt(in, "Enter col (1-3) for player " + player, 1, COLS);
                rowMove -= 1;
                colMove -= 1;

                while (!isValidMove(rowMove, colMove)) {
                    System.out.print("That space is taken, try again. \n");
                    rowMove = SafeInput.getRangedInt(in, "Enter row (1-3) for player " + player, 1, ROWS);
                    colMove = SafeInput.getRangedInt(in, "Enter col (1-3) for player " + player, 1, COLS);
                    rowMove -= 1;
                    colMove -= 1;
                }

                board[rowMove][colMove] = player;
                moveCount += 1;

                if (moveCount >= 5) {
                    if (isWin(player)) {
                        display();
                        System.out.print("Player " + player + " wins! \n");
                        gameOver = true;
                    } else if (isTie()) {
                        display();
                        System.out.print("The game is a tie! \n");
                        gameOver = true;
                    }
                }

                if (!gameOver) {
                    if (player.equals("X")) {
                        player = "O";
                    } else {
                        player = "X";
                    }
                }
            }

            playAgain = SafeInput.getYNConfirm(in, "Play again?");
        }

        System.out.print("Thanks for playing! \n");
    }

    private static void clearBoard() {
        for (int r = 0; r < ROWS; r += 1) {
            for (int c = 0; c < COLS; c += 1) {
                board[r][c] = " ";
            }
        }
    }

    private static void display() {
        System.out.print("\n");
        for (int r = 0; r < ROWS; r += 1) {
            System.out.print(" ");
            for (int c = 0; c < COLS; c += 1) {
                System.out.print(board[r][c]);
                if (c < COLS - 1) {
                    System.out.print(" | ");
                }
            }
            System.out.print("\n");
            if (r < ROWS - 1) {
                System.out.print("-----------\n");
            }
        }
        System.out.print("\n");
    }

    private static boolean isValidMove(int row, int col) {
        return board[row][col].equals(" ");
    }

    private static boolean isWin(String player) {
        return isRowWin(player) || isColWin(player) || isDiagnalWin(player);
    }

    private static boolean isColWin(String player) {
        for (int c = 0; c < COLS; c += 1) {
            int count = 0;
            for (int r = 0; r < ROWS; r += 1) {
                if (board[r][c].equals(player)) {
                    count += 1;
                }
            }
            if (count == ROWS) {
                return true;
            }
        }
        return false;
    }

    private static boolean isRowWin(String player) {
        for (int r = 0; r < ROWS; r += 1) {
            int count = 0;
            for (int c = 0; c < COLS; c += 1) {
                if (board[r][c].equals(player)) {
                    count += 1;
                }
            }
            if (count == COLS) {
                return true;
            }
        }
        return false;
    }

    private static boolean isDiagnalWin(String player) {
        int count1 = 0;
        int count2 = 0;
        for (int i = 0; i < ROWS; i += 1) {
            if (board[i][i].equals(player)) {
                count1 += 1;
            }
            if (board[i][COLS - 1 - i].equals(player)) {
                count2 += 1;
            }
        }
        return count1 == ROWS || count2 == ROWS;
    }

    private static boolean isTie() {
        for (int r = 0; r < ROWS; r += 1) {
            for (int c = 0; c < COLS; c += 1) {
                if (board[r][c].equals(" ")) {
                    return false;
                }
            }
        }
        return true;
    }
}