import java.io.*;
import java.util.*;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(br.readLine());
		
        for (int t = 1; t <= T; t++) {
        	StringTokenizer st = new StringTokenizer(br.readLine());
        	int N = Integer.parseInt(st.nextToken());
        	int K = Integer.parseInt(st.nextToken());
        	
        	int[] V = new int[N];
        	int[] C = new int[N];
        	
        	for (int i = 0; i < N; i++) {
        		st = new StringTokenizer(br.readLine());
            	V[i] = Integer.parseInt(st.nextToken());
            	C[i] = Integer.parseInt(st.nextToken());
        	}
        	
        	int[][] dp = new int[N+1][K+1];
        	for (int i = 1; i <= N; i++) {
        		for (int j = 1; j <= K; j++) {
        			int v = V[i-1];
        			int c = C[i-1];
        			if (v > j) dp[i][j] = dp[i-1][j];
        			else dp[i][j] = Math.max(c + dp[i-1][j - v], dp[i-1][j]);
        		}
        	}
        	
        	System.out.println("#" + t + " " + dp[N][K]);
        }
	}
}
