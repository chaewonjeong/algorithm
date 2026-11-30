import java.util.*;
import java.io.*;

public class Main {

    static int count = 0;
    static StringBuilder answer = new StringBuilder();

    static void solution(int a, int b, int n){
        if(n==1){
            answer.append(a + " " + b + "\n");
            count++;
            return;
        }
        solution(a, 6-a-b, n-1);
        answer.append(a + " " + b + "\n");
        count++;
        solution(6-a-b, b, n-1);

    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        solution(1,3,n);
        System.out.println(count);
        System.out.println(answer.toString());

    }
}
