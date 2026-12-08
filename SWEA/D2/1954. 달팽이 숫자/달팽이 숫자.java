import java.util.*;

public class Solution {
	static int N;
	static int[] dx = {0, 1, 0, -1};
	static int[] dy = {1, 0, -1, 0};
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		for (int t = 1; t <= T; t++) {
			N = sc.nextInt();
			int[][] arr = new int[N][N];
			int x = 0, y = 0, d = 0;
			int val = 1;
			
			while (val <= N * N) {
				arr[x][y] = val++;
				int nx = x + dx[d];
				int ny = y + dy[d];
				if (!isInRange(nx, ny) || arr[nx][ny] != 0) {
					d = (d + 1) % 4;
					nx = x + dx[d];
					ny = y + dy[d];
				}
				x = nx;
				y = ny;
			}
			
			System.out.println("#" + t);
			for (int i = 0; i < N; i++) {
				for (int j = 0; j < N; j++) {
					System.out.print(arr[i][j] + " ");
				}
				System.out.println();
			}
		}
		sc.close();
	}
	
	private static boolean isInRange(int x, int y) {
		return 0 <= x && x < N && 0 <= y && y < N;
	}
}
