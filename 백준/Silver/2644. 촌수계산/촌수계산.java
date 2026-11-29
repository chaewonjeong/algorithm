import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());

        int A = Integer.parseInt(st.nextToken());
        int B = Integer.parseInt(st.nextToken());

        int m = Integer.parseInt(br.readLine());

        ArrayList<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i <= n; i++){
            graph.add(new ArrayList<>());
        }

        for(int i = 0; i < m; i++){
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken()); // 부모
            int y = Integer.parseInt(st.nextToken()); // 자식

            graph.get(x).add(y);
            graph.get(y).add(x);
        }

        int[] visited = new int[n + 1];
        Arrays.fill(visited, -1);

        Queue<Integer> queue = new ArrayDeque<>();

        queue.add(A);
        visited[A] = 0;

        while(!queue.isEmpty()){
            int cur = queue.poll();
            if(cur == B){
                System.out.println(visited[cur]);
                return;
            }

            for(int next : graph.get(cur)){
                if(visited[next] == -1){
                    visited[next] = visited[cur] + 1;
                    queue.add(next);
                }
            }

        }

        System.out.println(-1);
    }
}
