import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        char[] board = new char[N];
        int[] visited = new int[N];

        String str = br.readLine();

        for (int i = 0; i < N; i++) {
            board[i] = str.charAt(i);
        }

        Queue<Integer> queue = new ArrayDeque<>();
        visited[0] = 1;
        queue.add(0);

        int[] dirs = {1, K};

        while (!queue.isEmpty()) {
            int cur = queue.poll();

            if (cur == N-1) {
                System.out.println("YES");
                return;
            }

            for(int dir : dirs) {
                int next = cur + dir;
                if (next >= 0 && next < N) {
                    if(board[next] == '_' && visited[next] == 0){
                        visited[next] = 1;
                        queue.add(next);
                    }
                }
            }
        }

        System.out.println("NO");


    }
}
