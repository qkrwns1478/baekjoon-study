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
        	
        	for (int i = 0; i < N; i++) {
        		st = new StringTokenizer(br.readLine());
        		for (int j = 0; j < N; j++) {
        			arr[i][j] = Integer.parseInt(st.nextToken());
        		}
        	}
        	
        	int answer = 0;
        	for (int i = 0; i < N-(M-1); i++) {
        		for (int j = 0; j < N-(M-1); j++) {
        			int cur = 0;
        			for (int x = 0; x < M; x++) {
        				for (int y = 0; y < M; y++) {
        					cur += arr[i+x][j+y];
        				}
        			}
        			answer = Math.max(answer, cur);
        		}
        	}
        	
        	System.out.println("#" + t + " " + answer);
        }
	}
}