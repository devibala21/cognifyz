import java.util.*;

public class TicTacToe {
    static char[][] board = {
        {'1','2','3'},
        {'4','5','6'},
        {'7','8','9'}
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char player = 'X';
        int moves = 0;

        while (true) {
            printBoard();
            System.out.print("Player " + player + ", enter a position (1-9): ");
            int pos = sc.nextInt();
            if (!placeMark(pos, player)) {
                System.out.println("Invalid move. Try again.");
                continue;
            }
            moves++;
            if (checkWin(player)) {
                printBoard();
                System.out.println("Player " + player + " wins!");
                break;
            } else if (moves == 9) {
                printBoard();
                System.out.println("It's a draw!");
                break;
            }
            player = (player == 'X') ? 'O' : 'X';
        }
        sc.close();
    }

    static void printBoard() {
        for (char[] row : board) {
            for (char cell : row)
                System.out.print(cell + " ");
            System.out.println();
        }
    }

    static boolean placeMark(int pos, char mark) {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == (char)(pos + '0')) {
                    board[i][j] = mark;
                    return true;
                }
        return false;
    }

    static boolean checkWin(char mark) {
        for (int i = 0; i < 3; i++)
            if ((board[i][0] == mark && board[i][1] == mark && board[i][2] == mark) ||
                (board[0][i] == mark && board[1][i] == mark && board[2][i] == mark))
                return true;
        return (board[0][0] == mark && board[1][1] == mark && board[2][2] == mark) ||
               (board[0][2] == mark && board[1][1] == mark && board[2][0] == mark);
    }
}
