import java.util.*;
public class tictactoe{
    char[][] board=new char[3][3];
    char currPlayer='X';
    Scanner sc=new Scanner(System.in);
    public tictactoe(){
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                board[i][j]=' ';
            }
        }
    }
    public void startGame(){
     boolean gameEnd=false;
     System.out.println("Tic Tac Toe Game Started!");
     while(!gameEnd){
        printBoard();
        System.out.println("Player "+currPlayer+"'s turn:");
        int row=-1;
        int col=-1;
        boolean validMove=false;
        while(!validMove){
            try {
                System.out.println("Enter row (1,2, or 3): ");
                row=sc.nextInt()-1;
                System.out.println("Enter column (0, 1, or 2): ");
                col=sc.nextInt()-1;
                if(move(row,col)){
                    validMove=true;
                } else {
                    System.out.println("Invalid move. Try again.");
                }

            } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter numbers for row and column.");
                    sc.next(); 
                }
        }
        if(isWinner()){
            printBoard();
            System.out.println("Player "+currPlayer+" wins!");
            gameEnd=true;
        }
        else if(isFull()){
            printBoard();
            System.out.println("The game is a draw!");
            gameEnd=true;
        }
        else{
            switchPlayer();
        }

           System.out.println("Game over!");
     }
    }
    public void printBoard(){
        System.out.println("-------------");
        for(int i=0;i<3;i++){
            System.out.print("| ");
            for(int j=0;j<3;j++){
                System.out.print(board[i][j]+" | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }
    public boolean move(int r,int c){
        if(r>=0 && r<3 && c>=0 && c<3 && board[r][c]==' '){
            board[r][c]=currPlayer;
            return true;
        }
        return false;
    }
    public boolean isWinner(){
        return (checkRows() || checkCols() || checkDiags());
    }
    private boolean checkRows(){
        for(int i=0;i<3;i++){
          if(board[i][0]!=' ' && board[i][0]==board[i][1] && board[i][1]==board[i][2]){
            return true;
          }
        }
          return false;

    }
    private boolean checkCols(){
        for(int i=0;i<3;i++){
          if((board[0][i]!=' ') &&( board[0][i]==board[1][i]) && (board[1][i]==board[2][i])){
            return true;
          }
        }
          return false;
    }
    private boolean checkDiags(){
        if(board[0][0]!=' ' && board[0][0]==board[1][1] && board[1][1]==board[2][2]){
            return true;
        }
        if(board[0][2]!=' ' && board[0][2]==board[1][1] && board[1][1]==board[2][0]){
            return true;
        }
        return false;
    }

    public boolean isFull(){
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(board[i][j]==' '){
                    return false;
                }
            }
        }
            return true;
    }
    public void switchPlayer(){
        currPlayer=(currPlayer=='X')?'O':'X';
    }
    public static void main(String args[]){
        tictactoe game=new tictactoe();
        game.startGame();
    }


}