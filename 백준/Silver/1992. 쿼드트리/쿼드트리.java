import java.util.*;
import java.io.*;


public class Main {

    static int[][] board;
    static StringBuilder answer = new StringBuilder();

    static boolean isSame(int x, int y, int n){
        int base = board[x][y];
        for (int i = x; i < x + n; i++) {
            for (int j = y; j < y + n; j++) {
                if(board[i][j] != base){
                    return false;
                }
            }
        }
        return true;
    }

    static void solution(int x, int y, int n){
        if (isSame(x,y,n)){
            answer.append(board[x][y]);
            return;
        }

        int half = n/2;

        answer.append("(");
        solution(x,y,half);
        solution(x,y+half, half);
        solution(x+half,y,half);
        solution(x+half,y+half,half);
        answer.append(")");

    }
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        board = new int[n][n];

        for(int i = 0; i < n; i++){
            String line = br.readLine();
            for(int j = 0; j < n; j++){
                board[i][j] = line.charAt(j) - '0';
            }
        }
        solution(0, 0, n);
        System.out.println(answer);
    }
}
