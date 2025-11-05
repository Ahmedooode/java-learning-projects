package chessgame;

import javax.swing.*;
import java.awt.*;

//---------------------------------------------------------
import java.awt.Point;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

//---------------------------------------------------------


public class ChessGame extends JFrame {


    private JPanel board, selected;
    private int index = -1, distination = -1;
    private String color = "", piece = "";
    private boolean player = true;


    public ChessGame() {


        this.setTitle("Chess Game");
        this.setSize(800, 800);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        chessBoard();

        addAllPieces();

        addMouseClickListener();

        add(board);
        this.setLocationRelativeTo(null); //show the frame of chess board in the center of screen
        this.setVisible(true);
    }

    private boolean black = true;

    private void chessBoard() {
        board = new JPanel(new GridLayout(8, 8, 2, 2));
        for (int i = 0; i < 64; i++) {
            JPanel square = new JPanel(new BorderLayout());
            board.add(square);
            if (black) {
                square.setBackground(Color.BLACK);
                if (i % 8 != 7) {
                    black = !black;
                }
            } else {
                square.setBackground(Color.WHITE);
                if (i % 8 != 7) {
                    black = !black;
                }
            }

        }

    }

    private void addAllPieces() {


//        adding of pawns just in this loop :

        int index = 8; // Declare and initialize `index`
        String path = "/Images/black/Pawn.png"; // Declare and initialize `path`
        for (int i = 1; i <= 16; i++) {
            addPieces(index, path);
            if (i == 8) {
                index = 47;
                path = "/Images/white/Pawn.png";
            }
            index++;
        }

        addPieces(0, "/Images/black/Rook.png");
        addPieces(1, "/Images/black/Knight.png");
        addPieces(2, "/Images/black/Bishop.png");
        addPieces(3, "/Images/black/King.png");
        addPieces(4, "/Images/black/Queen.png");
        addPieces(5, "/Images/black/Bishop.png");
        addPieces(6, "/Images/black/Knight.png");
        addPieces(7, "/Images/black/Rook.png");


        addPieces(56, "/Images/white/Rook.png");
        addPieces(57, "/Images/white/Knight.png");
        addPieces(58, "/Images/white/Bishop.png");
        addPieces(59, "/Images/white/King.png");
        addPieces(60, "/Images/white/Queen.png");
        addPieces(61, "/Images/white/Bishop.png");
        addPieces(62, "/Images/white/Knight.png");
        addPieces(63, "/Images/white/Rook.png");

    }

    private void addPieces(int index, String path) {
        JPanel pan = (JPanel) board.getComponent(index);
        try {
            JLabel img = new JLabel(new ImageIcon(getClass().getResource(path)));
            pan.add(img, BorderLayout.CENTER);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void addMouseClickListener() {
        board.addMouseListener(new MouseListener() {

            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    if (e.getButton() == 1) {
                        removeBorder();
                        index = getComponentIndex(e.getPoint());

                        selected = (JPanel) board.getComponent(index);
                        if (selected.getComponentCount() > 0 && isplayer(index)) {
                            getInfoFromIndex();
                            if (piece.equals("Pawn")) {
                                soldiersSelected();
                            }else if (piece.equals("Rook")) {
                                rookSelected();
                            }else if (piece.equals("Knight")) {
                                knightSelected();
                            }else if (piece.equals("Bishop")) {
                                bishopSelected();
                            }else if (piece.equals("King")) {
                                kingSelected();
                            }else if (piece.equals("Queen")) {
                                queenSelected();
                            }
                            setBorder(index, Color.MAGENTA);
                        }else{
                            color = piece = "";
                        }
                    } else if (e.getButton() == 3) {
                        distination = getComponentIndex(e.getPoint());
                        try{
                            if(isSelected(distination)){
                                if(isEnmey(distination) || isEmpty(distination) && isKing(distination)){
                                    JPanel panel = (JPanel) board.getComponent(index);
                                    JLabel label = (JLabel) panel.getComponent(0);

                                    panel.removeAll();
                                    panel.revalidate();
                                    panel.repaint();

                                    panel = (JPanel) board.getComponent(distination);
                                    panel.removeAll();
                                    panel.add(label, BorderLayout.CENTER);
                                    panel.revalidate();
                                    panel.repaint();

                                    player = !player;  //to change between player black and white

//                                    | (color.equals("white") && (distination >=0 && distination <=7))

                                    removeBorder();
                                    index = distination;
                                    isCheckmate();
                                }
                            }
                        }catch(Exception ex){}
                    }
                } catch (Exception ex) {
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {

            }

            @Override
            public void mouseExited(MouseEvent e) {

            }
        });
    }

    private int getComponentIndex(Point p)  {
        for(int i=0; i<board.getComponentCount();i++)
            if(board.getComponent(i) == board.getComponentAt(p)){
                return i;

        }
        return -1;
    }

    private void getInfoFromIndex() {
        if (selected.getComponentCount() > 0) {
            try {
                JLabel label = (JLabel) selected.getComponent(0);

                if (label.getIcon().toString().contains("black")) {
                    color = "black";
                } else {
                    color = "white";
                }
                if (label.getIcon().toString().contains("Bishop")) {
                    piece = "Bishop";
                } else if (label.getIcon().toString().contains("King")) {
                    piece = "King";
                } else if (label.getIcon().toString().contains("Knight")) {
                    piece = "Knight";
                } else if (label.getIcon().toString().contains("Queen")) {
                    piece = "Queen";
                } else if (label.getIcon().toString().contains("Pawn")) {
                    piece = "Pawn";
                } else if (label.getIcon().toString().contains("Rook")) {
                    piece = "Rook";
                }
            } catch (Exception e) {
            }
        }
    }

    private void soldiersSelected() {
        try {
            int sign = -1, cond = 48;
            if (color.equals("black")) {
                sign = 1;
                cond = 8;
            }
//            if (isEmpty(index + (sign * 8))) {
//                setBorder(index + (sign * 8));
//                if(index >= cond && index <= cond+7 && isEmpty(index + (sign* 8))){
//                    setBorder(index + (sign * 8) + (sign * 8));
//
//                }
//            }
//            logical error in this condition because
//            it can'nt check the second square is Empty if is want to
//            move two steps from original position of pawn , and
//            the correct function is:
            if (index >= cond && index <= cond + 7 && isEmpty(index + (sign * 8)) && isEmpty(index + (sign * 8) + (sign * 8))) {
                setBorder(index + (sign * 8) + (sign * 8));
            }

            if(index%8 == 0 ){
                if(color.equals("black")){
                    if(isEnmey(index + (sign*9))){
                        setBorderRed(index + (sign*9));
                    }
                }else {
                    if(isEnmey(index + (sign*7))){
                        setBorderRed(index + (sign*7));
                    }
                }
            }else if(index%8 == 7) {
                if (color.equals("black")) {
                    if (isEnmey(index + (sign * 7))) {
                        setBorderRed(index + (sign * 7));
                    }
                } else {
                    if (isEnmey(index + (sign * 9))) {
                        setBorderRed(index + (sign * 9));
                    }
                }
                }else{
                    if (isEnmey(index + (sign * 7))) {
                        setBorderRed(index + (sign * 7));
                    }
                    if(isEnmey(index + (sign * 9))){
                        setBorderRed(index + (sign * 9));
                    }
                }

        } catch (Exception ex) {
        }
    }

    private void rookSelected(){
        try{
            int count = 8;
            for(int i=1 ; i<=8 ; i++){
                if(isEmpty(index + count)){
                    setBorder(index + count);
                }else{
                    if(isEnmey(index + count)){
                        setBorderRed(index + count);
                    }
                    break;
                }
                count += 8;
            }

            count = 8;
            for(int i=1 ; i<=8 ; i++){
                if(isEmpty(index - count)){
                    setBorder(index - count);
                }else{
                    if(isEnmey(index - count)){
                        setBorderRed(index - count);
                    }
                    break;
                }
                count += 8;
            }


            count = 1;
            for(int i=1 ; i<=8 ; i++){
                if(index%8 == 7)
                    break;
                if(isEmpty(index + count)){
                    setBorder(index + count);
                }else{
                    if(isEnmey(index + count)){
                        setBorderRed(index + count);
                    }
                    break;
                }
                if(index + count%8 == 7)
                    break;
                count += 1;
            }

            count = 1;
            for(int i=1 ; i<=8 ; i++){
                if(index%8 == 0)
                    break;
                if(isEmpty(index - count)){
                    setBorder(index - count);
                }else{
                    if(isEnmey(index - count)){
                        setBorderRed(index - count);
                    }
                    break;
                }
                if((index - count) %8 == 0)
                    break;
                count += 1;
            }
        }catch(Exception e){}
    }

    private void knightSelected(){
        try{
            int totalindex = index + 17;
            if(totalindex <= 63){
                if((index%8 != 7) && index <= 46){
                    if(isEmpty(totalindex)){
                        setBorder(totalindex);
                    }
                }else{
                    if(isEnmey(totalindex)){
                        setBorderRed(totalindex);
                    }
                }
            }

            totalindex = index + 15;
            if(totalindex <= 63){
                if((index%8 != 7) && index <= 46){
                    if(isEmpty(totalindex)){
                        setBorder(totalindex);
                    }
                }else{
                    if(isEnmey(totalindex)){
                        setBorder(totalindex);
                    }
                }
            }

            totalindex = index - 15;
            if(totalindex >= 0){
                if((index%8 != 7) && index > 15){
                    if(isEmpty(totalindex)){
                        setBorder(totalindex);
                    }
                }else{
                    if(isEnmey(totalindex)){
                        setBorderRed(totalindex);
                    }
                }
            }

            totalindex = index - 17;
            if(totalindex >= 0){
                if((index%8 != 0) && index > 15){
                    if(isEmpty(totalindex)){
                        setBorder(totalindex);
                    }
                }else{
                    if(isEnmey(totalindex)){
                        setBorderRed(totalindex);
                    }
                }
            }
        }catch(Exception e){}
    }

    private void bishopSelected(){
        try{
            int totalindex = index + 9;
            for(int i=1 ;i<=8; i++){
                if(totalindex<=63){
                    if((index%8 != 7) && index <=55){
                        if(isEmpty(totalindex)){
                            setBorder(totalindex);
                        }else{
                            if(isEnmey(totalindex)){
                                setBorderRed(totalindex);
                            }
                            break;
                        }
                    }
                }
                totalindex += 9;
                if((totalindex %8 == 0)){
                    break;
                }
            }

            totalindex = index + 7;
            for(int i=1 ;i<=8; i++){
                if(totalindex<=63){
                    if((index%8 != 0) && index <=55){
                        if(isEmpty(totalindex)){
                            setBorder(totalindex);
                        }else{
                            if(isEnmey(totalindex)){
                                setBorderRed(totalindex);
                            }
                            break;
                        }
                    }
                }
                totalindex += 7;
                if((totalindex %8 == 7)){
                    break;
                }
            }

            totalindex = index - 7;
            for(int i=1 ;i<=8; i++){
                if(totalindex >= 0){
                    if((index%8 != 7) && index <= 7 ){
                        if(isEmpty(totalindex)){
                            setBorder(totalindex);
                        }else{
                            if(isEnmey(totalindex)){
                                setBorderRed(totalindex);
                            }
                            break;
                        }
                    }
                }
                totalindex -= 7;
                if((totalindex %8 == 0)){
                    break;
                }
            }


            totalindex = index - 9;
            for(int i=1 ;i<=8; i++){
                if(totalindex >= 0){
                    if((index%8 != 7) && index > 7){
                        if(isEmpty(totalindex)){
                            setBorder(totalindex);
                        }else{
                            if(isEnmey(totalindex)){
                                setBorderRed(totalindex);
                            }
                            break;
                        }
                    }
                }
                totalindex += 9;
                if((totalindex %8 == 7)){
                    break;
                }
            }



        }catch(Exception ex){}
    }

    private void kingSelected(){
        try{
            int arr[] = {8 , -8, 1, -1, 9 ,-9, 7, -7};
            for(int i = 0; i<8; i++){
                try{
                    int totalindex = index + arr[i];
                    if((index %8) == 7 && (totalindex % 8 == 0) || (index %8) == 0 && (totalindex % 8 == 7))
                        continue;

                    if(isEmpty(totalindex)){
                       setBorder(totalindex);
                    }else{
                        if(isEnmey(totalindex)){
                            setBorderRed(totalindex);
                        }
                    }
                }catch(Exception e){}
            }
        }catch(Exception ex){}
    }

    private void queenSelected(){
        try{
            bishopSelected();
            rookSelected();
            kingSelected();

        }catch(Exception e){}
    }

    private void removeBorder(){
        for(int i=0;i<board.getComponentCount();i++){
            JPanel panel  = (JPanel) board.getComponent(i);
            panel.setBorder(null);
        }
    }

    private boolean isEmpty(int index) {
        try {
            JPanel panel = (JPanel) board.getComponent(index);
            if (panel.getComponentCount() == 0) {
                return true;
            }
        } catch (Exception ex) {
        }
        return false;
    }

    private boolean isplayer(int index){
        try{
            String c = player == true ? "black" : "white";
            JPanel panel = (JPanel) board.getComponent(index);
            JLabel label = (JLabel) panel.getComponent(0);
            if(label.getIcon().toString().contains(c))
                return true;
        }catch (Exception e){}
        return false;
    }

    private boolean isSelected(int index){
        JPanel panel = (JPanel) board.getComponent(index);
        return panel.getBorder() != null;
    }

    private boolean isKing(int index){
        try{
            JPanel panel = (JPanel) board.getComponent(index);
            JLabel label = (JLabel) panel.getComponent(0);
            if(label.getIcon().toString().contains("King"))
                return true;
        }catch (Exception ex){}
        return false;
    }

    private void setBorder(int index){
        JPanel panel = (JPanel) board.getComponent(index);
        panel.setBorder(BorderFactory.createLineBorder(new Color(150, 0,255), 3));
    }

    private void setBorderRed(int index){
        JPanel panel = (JPanel) board.getComponent(index);
        panel.setBorder(BorderFactory.createLineBorder(Color.RED , 3));
    }

    private void setBorder(int index, Color c ){
        JPanel panel = (JPanel) board.getComponent(index);
        panel.setBorder(BorderFactory.createLineBorder(c, 3));
    }

    private boolean isEnmey(int index){
        try{
            JPanel panel = (JPanel) board.getComponent(index);
            JLabel label = (JLabel) board.getComponent(0);
            if(label.getIcon().toString().contains("black") && color.equals("black")){
                return false;
            }else if(label.getIcon().toString().contains("white") && color.equals("white")){
                return false;
            }else {
                return true;
            }
        }catch(Exception ex){}
        return false;
    }

    private boolean isCheckmate(){
        if (piece.equals("Pawn")) {
            soldiersSelected();
        }else if (piece.equals("Rook")) {
            rookSelected();
        }else if (piece.equals("Knight")) {
            knightSelected();
        }else if (piece.equals("Bishop")) {
            bishopSelected();
        }else if (piece.equals("King")) {
            kingSelected();
        }else if (piece.equals("Queen")) {
            queenSelected();
        }
        int index = getEnemyKingIndex();
        if(isSelected(index)){
            removeBorder();
            setBorderRed(index);
            Toolkit.getDefaultToolkit().beep();
            return true;
        }else{
            removeBorder();
    }
        return false;
        }

    private int getEnemyKingIndex(){
        String c;
        if(color.equals("black")){
            c = "white";
        }else
            c = "black";

        for(int i=0 ; i<64; i++){
            try{
                JPanel panel = (JPanel) board.getComponent(i);
                JLabel label = (JLabel) panel.getComponent(0);

                if(label.getIcon().toString().contains("/Images/" + c + "/King.png"))
                    return i;
            }catch(Exception ex){}
        }
        return -1;
    }

    public static void main(String[] args) {
        new ChessGame();
    }
}




