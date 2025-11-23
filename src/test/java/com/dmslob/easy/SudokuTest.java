package com.dmslob.easy;

import org.testng.annotations.Test;

import java.util.HashSet;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class SudokuTest {

    @Test
    void should_test() {
        // given
        String[][] board = {
                {"5", "3", ".", ".", "7", ".", ".", ".", "."},
                {"6", ".", ".", "1", "9", "5", ".", ".", "."},
                {".", "9", "8", ".", ".", ".", ".", "6", "."},
                {"8", ".", ".", ".", "6", ".", ".", ".", "3"},
                {"4", ".", ".", "8", ".", "3", ".", ".", "1"},
                {"7", ".", ".", ".", "2", ".", ".", ".", "6"},
                {".", "6", ".", ".", ".", ".", "2", "8", "."},
                {".", ".", ".", "4", "1", "9", ".", ".", "5"},
                {".", ".", ".", ".", "8", ".", ".", "7", "9"}
        };
        // when
        boolean isValidSudoku = isValidSudoku(board);
        // then
        assertThat(isValidSudoku).isTrue();
    }

    boolean isValidSudoku(String[][] board) {
        // validate rows
        for (int i = 0; i < board.length; i++) {
            var s = new HashSet<String>();
            for (int j = 0; j < board[i].length; j++) {
                var item = board[i][j];
                if (s.contains(item)) {
                    return false;
                } else if (!item.equals(".")) {
                    s.add(item);
                }
            }
        }
        // validate columns
        for (int i = 0; i < board.length; i++) {
            var s = new HashSet<String>();
            for (int j = 0; j < board[i].length; j++) {
                var item = board[j][i];
                if (s.contains(item)) {
                    return false;
                } else if (!item.equals(".")) {
                    s.add(item);
                }
            }
        }
        return true;
    }
}
