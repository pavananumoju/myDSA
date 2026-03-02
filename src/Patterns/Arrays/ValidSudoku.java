package Patterns.Arrays;

import java.util.HashSet;
import java.util.Set;

public class ValidSudoku {

    // Core logic
    public static boolean solve(char[][] board) {

        Set<Character>[] rowSet = new HashSet[9];
        Set<Character>[] colSet = new HashSet[9];
        Set<Character>[] gridSet = new HashSet[9];

        for(int i =0;i<9;i++){
            rowSet[i] = new HashSet<>();
        }
        for(int i =0;i<9;i++){
            colSet[i] = new HashSet<>();
        }
        for(int i =0;i<9;i++){
            gridSet[i] = new HashSet<>();
        }

        boolean isPresentInRow = false;
        boolean isPresentInCol = false;
        boolean isPresentInGrid = false;

        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j] != '.'){
                    isPresentInRow = rowSet[i].contains(board[i][j]);
                    isPresentInCol = colSet[j].contains(board[i][j]);
                    isPresentInGrid = gridSet[(i/3)*3+j/3].contains(board[i][j]);

                    if(isPresentInRow || isPresentInCol || isPresentInGrid){
                        return false;
                    }
                    rowSet[i].add(board[i][j]);
                    colSet[j].add(board[i][j]);
                    gridSet[(i/3)*3+j/3].add(board[i][j]);
                }
            }
        }
        return true;

//        for(int i=0;i<9;i++){
//            System.out.println(colSet[i]);
//        }

    }

    public static void main(String[] args) {

        // Define test input(s)
        char[][] board = {
                {'5','3','.','.','7','.','.','.','.'},
                {'6','.','.','1','9','5','.','.','.'},
                {'7','9','8','.','.','.','.','6','.'},
                {'8','.','.','.','6','.','.','.','3'},
                {'4','.','.','8','.','3','.','.','1'},
                {'.','.','.','.','2','.','.','.','6'},
                {'.','6','.','.','.','.','2','8','.'},
                {'.','.','.','4','1','9','.','.','5'},
                {'.','.','.','.','8','.','.','7','9'}
        };

        // Call solve()
        boolean result = solve(board);
        System.out.println("Valid Sudoku: "+String.valueOf(result).toUpperCase());
        // Print result
    }
}