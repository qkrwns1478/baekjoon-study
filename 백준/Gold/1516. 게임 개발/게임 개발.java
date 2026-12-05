import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());
		
		int time[] = new int[N+1];
		int indegree[] = new int[N+1];
		List<List<Integer>> graph = new ArrayList<>();
		for (int i = 0; i <= N; i++) graph.add(new ArrayList<>());
		
		for (int i = 1; i <= N; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			time[i] = Integer.parseInt(st.nextToken());
			while (true) {
				int n = Integer.parseInt(st.nextToken());
				if (n == -1) break;
				graph.get(n).add(i);
				indegree[i]++;
			}
		}
		
		Queue<Integer> queue = new ArrayDeque<>();
		int[] answer = new int[N+1];
		
		for (int i = 1; i <= N; i++) {
			if (indegree[i] == 0) {
				queue.add(i);
				answer[i] = time[i];
			}
		}
		
		while (!queue.isEmpty()) {
			int cur = queue.poll();
			for (int nxt: graph.get(cur)) {
				answer[nxt] = Math.max(answer[nxt], time[nxt] + answer[cur]);
				if (--indegree[nxt] == 0) queue.add(nxt);
			}
		}
		
		for (int i = 1; i <= N; i++) System.out.println(answer[i]);
		br.close();
	}
}
