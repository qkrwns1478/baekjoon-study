import java.io.*;
import java.util.*;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(br.readLine());
		StringTokenizer st;
        for (int t = 1; t <= T; t++) {
        	st = new StringTokenizer(br.readLine());
        	int N = Integer.parseInt(st.nextToken());
        	int M = Integer.parseInt(st.nextToken());
        	int[][] arr = new int[N][N];
        	int[][] sum = new int[N+1][N+1];
        	
        	for (int i = 0; i < N; i++) {
        		st = new StringTokenizer(br.readLine());
        		for (int j = 0; j < N; j++) {
        			arr[i][j] = Integer.parseInt(st.nextToken());
        			sum[i+1][j+1] = arr[i][j] + sum[i][j+1] + sum[i+1][j] - sum[i][j];
        		}
        	}
        	
        	int answer = 0;
        	for (int i = M; i <= N; i++) {
        		for (int j = M; j <= N; j++) {
        			int cur = sum[i][j] - sum[i-M][j] - sum[i][j-M] + sum[i-M][j-M];
        			answer = Math.max(answer, cur);
        		}
        	}
        	
        	System.out.println("#" + t + " " + answer);
        }
	}
}
