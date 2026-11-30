import java.util.*;
import java.io.*;

public class Main{

    static char [][] board;

    static void recursion(int x, int y, int n){
        if(n==1) {
            board[x][y] = '*';
            return;
        }

        int size = n/3;

        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                if(i==1&&j==1){
                    continue;
                }

                recursion(x+i*size,y+j*size, size);
            }
        }

    }


    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        board = new char[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], ' ');
        }

        recursion(0, 0, n);

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            sb.append(board[i]).append("\n");
        }

        System.out.print(sb);



    }
}

