import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("If you want to start a game \n1.Yes \nor else \n2.No ");
        System.out.print("Enter the Number: ");
        int num=sc.nextInt();
        if (num==1){
            System.out.print("Enter Rows: ");
            int row=sc.nextInt();
            System.out.print("Enter colum: ");
            int col=sc.nextInt();
            SnackGame snackGame = new SnackGame(row,col);
            snackGame.start();
            System.out.println();
            System.out.println("Thank You For Visiting");
        }else if(num==2){
            System.out.println("Exting...");
        }else {
            System.out.println("Invalid Input!");
        }
    }
}

class SnackGame{
    private final char[][] board;
    private final Queue<Node> snackBody=new LinkedList<>();
    private final Queue<Node> foodQueue=new LinkedList<>();
    private final Random random=new Random();
    private int currentRow=0;
    private int currentCol=0;
    private char currentHead='⋗';

    public SnackGame(int rows,int cols){
        board = new char[rows][cols];
        snackBody.add(new Node(0,0));
        board[0][0] = currentHead;
        generateFoodPosition();
        placeFood();
    }

    public void start(){
        Scanner sc = new Scanner(System.in);
        printBoard();

        while(true){
            System.out.print("Enter move (W,S,A,D): ");
            char move=sc.next().toUpperCase().charAt(0);
            if (makeMove(move)){
                printBoard();
            }else{
                System.out.println("Game Over!");
                break;
            }
        }
        sc.close();
    }

    private boolean makeMove(char direction){
        int newRow=currentRow,newCol=currentCol;
        char newHead;

        switch (direction){
            case 'W': newRow--; newHead='▲'; break;
            case 'S': newRow++; newHead='▼'; break;
            case 'A': newCol--; newHead='⋖'; break;
            case 'D': newCol++; newHead='⋗'; break;
            default:
                System.out.println("Invalid Move! Use W,S,A,D");
                return true;
        }

        if (!isValidMove(newRow,newCol)){
            return false;
        }
        if (board[newRow][newCol]=='☺'){
            placeFood();
        }else{
            Node tail = snackBody.poll();
            board[tail.row][tail.col]='\0';
        }
        board[currentRow][currentCol]='▢';
        snackBody.add(new Node(newRow,newCol));
        currentRow=newRow;
        currentCol=newCol;
        currentHead=newHead;
        board[newRow][newCol]=currentHead;

        return true;
    }

    private boolean isValidMove(int row,int col){
        return row >=0 && row < board.length && col >= 0 && col < board[0].length && board[row][col] != '▢';
    }

    private void generateFoodPosition(){
        foodQueue.add(new Node(1,0));
        foodQueue.add(new Node(2,2));
        foodQueue.add(new Node(3,4));
        foodQueue.add(new Node(5,2));
        foodQueue.add(new Node(4,5));
    }

    private void placeFood(){
        Node food;
        if (!foodQueue.isEmpty()){
            food = foodQueue.poll();
        }else {
            do {
                food = new Node(random.nextInt(board.length),random.nextInt(board[0].length));
            }while (board[food.row][food.col]!='\0');
        }
        board[food.row][food.col] = '☺';
    }

    private void printBoard(){
        for (char[] row : board){
            for (char cell : row){
                System.out.print((cell == '\0'?'▩':cell)+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
}

class Node {
    final int row,col;
    Node(int row,int col){
        this.row=row;
        this.col=col;
    }
}