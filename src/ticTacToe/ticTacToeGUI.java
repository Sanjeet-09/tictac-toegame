package ticTacToe;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ticTacToeGUI extends JFrame {
    
    private char[][] board = new char[3][3];
    private char player = 'X';
    private boolean gameOver = false;
    private JButton[][] buttons = new JButton[3][3];
    private JLabel statusLabel;
    
    public ticTacToeGUI() {
        for(int row = 0; row < board.length; row++) {
            for(int col = 0; col < board[row].length; col++) {
                board[row][col] = ' ';
            }
        }
        
        setTitle("Tic Tac Toe Game");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        

        JPanel statusPanel = new JPanel();
        statusLabel = new JLabel("Player X's turn");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 18));
        statusPanel.add(statusLabel);
        add(statusPanel, BorderLayout.NORTH);
        
     
        JPanel boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(3, 3, 5, 5));
        boardPanel.setBackground(Color.BLACK);
        
     
        for(int row = 0; row < 3; row++) {
            for(int col = 0; col < 3; col++) {
                final int r = row;
                final int c = col;
                
                buttons[row][col] = new JButton("");
                buttons[row][col].setFont(new Font("Arial", Font.BOLD, 60));
                buttons[row][col].setFocusPainted(false);
                buttons[row][col].setBackground(Color.WHITE);
                
                buttons[row][col].addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if(!gameOver && board[r][c] == ' ') {
                            makeMove(r, c);
                        }
                    }
                });
                
                boardPanel.add(buttons[row][col]);
            }
        }
        
        add(boardPanel, BorderLayout.CENTER);
        
        
        JPanel resetPanel = new JPanel();
        JButton resetButton = new JButton("New Game");
        resetButton.setFont(new Font("Arial", Font.BOLD, 16));
        resetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetGame();
            }
        });
        resetPanel.add(resetButton);
        add(resetPanel, BorderLayout.SOUTH);
        
        setVisible(true);
    }
    
    private void makeMove(int row, int col) {
        board[row][col] = player;
        buttons[row][col].setText(String.valueOf(player));
        
        if(player == 'X') {
            buttons[row][col].setForeground(Color.BLUE);
        } else {
            buttons[row][col].setForeground(Color.RED);
        }
        
        gameOver = haveWon(board, player);
        
        if(gameOver) {
            statusLabel.setText("Player " + player + " Has Won!");
            statusLabel.setForeground(Color.GREEN);
            disableAllButtons();
        } else if(isBoardFull()) {
            statusLabel.setText("It's a Draw!");
            statusLabel.setForeground(Color.ORANGE);
            gameOver = true;
        } else {
            if(player == 'X') {
                player = 'O';
            } else {
                player = 'X';
            }
            statusLabel.setText("Player " + player + "'s turn");
        }
    }
    
    private boolean isBoardFull() {
        for(int row = 0; row < board.length; row++) {
            for(int col = 0; col < board[row].length; col++) {
                if(board[row][col] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
    
    private void disableAllButtons() {
        for(int row = 0; row < 3; row++) {
            for(int col = 0; col < 3; col++) {
                buttons[row][col].setEnabled(false);
            }
        }
    }
    
    private void resetGame() {
        for(int row = 0; row < board.length; row++) {
            for(int col = 0; col < board[row].length; col++) {
                board[row][col] = ' ';
                buttons[row][col].setText("");
                buttons[row][col].setEnabled(true);
                buttons[row][col].setBackground(Color.WHITE);
            }
        }
        player = 'X';
        gameOver = false;
        statusLabel.setText("Player X's turn");
        statusLabel.setForeground(Color.BLACK);
    }
    
    public static boolean haveWon(char[][] board, char player) {
        for(int row = 0; row < board.length; row++) {
            if(board[row][0] == player && board[row][1] == player && board[row][2] == player) {
                return true;
            }
        }
        
        for(int col = 0; col < board.length; col++) {
            if(board[0][col] == player && board[1][col] == player && board[2][col] == player) {
                return true;
            }
        }
        
        if(board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            return true;
        }
        if(board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            return true;
        }
        return false;
    }
    
    public static void printBoard(char[][] board) {
        for(int row = 0; row < board.length; row++) {
            for(int col = 0; col < board[row].length; col++) {
                System.out.print(board[row][col] + " | ");
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ticTacToeGUI();
            }
        });
    }
}