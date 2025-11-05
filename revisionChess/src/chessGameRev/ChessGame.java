package chessGameRev;


import javax.swing.*;
import java.awt.*;

import java.awt.Point;



public class ChessGame extends JFrame {
    private JPanel board;


// first : define the constructor
public ChessGame(){
    this.setTitle("Chess Game Revision");
    this.setSize(800,800);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    chessBoard();

    addAllPieces();


    add(board);
    this.setLocationRelativeTo(null);
    this.setVisible(true);
}
    private boolean black = true;
//second : make the board of chess
    private void chessBoard(){
        board = new JPanel(new GridLayout(8,8,2,2));
        for (int i=0; i<64 ; i++){
            JPanel square = new JPanel(new BorderLayout());
            board.add(square);
            if(black){
                square.setBackground(Color.black);
                if(i%8 != 7) {
                    black = !black;
                }
                }else{
                    square.setBackground(Color.WHITE);
                    if(i%8 != 7){
                        black = !black;
                    }
                }

        }
    }

    private void addAllPieces(){
        int index = 8;
        String path = "/Images/black/Pawn.png";
        for(int i=1 ; i<=16 ; i++){
            addPieces(index,path);
            if(i==8){
                index = 47;
                path = "/Images/white/Pawn.png";
            }
            index++;
        }
        addPieces(0,"/Images/black/Rook.png");
        addPieces(1,"/Images/black/Knight.png");
        addPieces(2,"/Images/black/Bishop.png");
        addPieces(3,"/Images/black/King.png");
        addPieces(4,"/Images/black/Queen.png");
        addPieces(5,"/Images/black/Bishop.png");
        addPieces(6,"/Images/black/Knight.png");
        addPieces(7,"/Images/black/Rook.png");


        addPieces(56,"/Images/white/Rook.png");
        addPieces(57,"/Images/white/Knight.png");
        addPieces(58,"/Images/white/Bishop.png");
        addPieces(59,"/Images/white/King.png");
        addPieces(60,"/Images/white/Queen.png");
        addPieces(61,"/Images/white/Bishop.png");
        addPieces(62,"/Images/white/Knight.png");
        addPieces(63,"/Images/white/Rook.png");

    }

    private void addPieces(int index , String path){
        JPanel pan = (JPanel) board.getComponent(index);
        try{
            JLabel img = new JLabel(new ImageIcon(getClass().getResource(path)));
            pan.add(img, BorderLayout.CENTER);
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }


    public static void main (String[]args){
        new ChessGame();
    }
}
