import java.io.*;
import java.util.*;

public class Main {
	static int H, W, flagKey, curCnt;
	static char[][] arr;
	static boolean[][] visited, isAcquired;
	static List<Integer> startX, startY;
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(br.readLine());
		for (int t = 1; t <= T; t++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			H = Integer.parseInt(st.nextToken());
			W = Integer.parseInt(st.nextToken());
			
			arr = new char[H][W];
			for (int i = 0; i < H; i++) {
				String str = br.readLine();
				for (int j = 0; j < W; j++) {
					arr[i][j] = str.charAt(j);
				}
			}
			
			flagKey = 0;
			String keys = br.readLine();
			if (!keys.equals("0")) {
				for (int i = 0; i < keys.length(); i++) {
					setKey(keys.charAt(i));
				}
			}
			
			startX = new ArrayList<>();
			startY = new ArrayList<>();
			for (int i = 0; i < H; i++) {
				checkEntrance(i, 0);
				checkEntrance(i, W-1);
			}
			for (int j = 0; j < W; j++) {
				checkEntrance(0, j);
				checkEntrance(H-1, j);
			}
			
			int N = startX.size();
			isAcquired = new boolean[H][W];
			curCnt = 0;
			while (true) {
				visited = new boolean[H][W];
				int prevflagKey = flagKey, prevCnt = curCnt;
				for (int i = 0; i < N; i++) {
					int sx = startX.get(i), sy = startY.get(i);
					if ('A' <= arr[sx][sy] && arr[sx][sy] <= 'Z')
						if (!canOpenDoor(arr[sx][sy])) continue;
					dfs(sx, sy);
				}
				if (prevflagKey == flagKey && prevCnt == curCnt) {
					break;
				}
			}
			
			System.out.println(curCnt);
		}
	}
	
	static void checkEntrance(int x, int y) {
		if (arr[x][y] != '*') {
			startX.add(x);
			startY.add(y);
		}
	}
	
	static int[] dx = {1, 0, -1, 0};
	static int[] dy = {0, 1, 0, -1};
	
	static void dfs(int sx, int sy) {
		Deque<Integer[]> stack = new ArrayDeque<>();
		stack.push(new Integer[] {sx, sy});
		visited[sx][sy] = true;
		
		while (!stack.isEmpty()) {
			Integer[] cur = stack.pop();
			int x = cur[0], y = cur[1];
			
			if (arr[x][y] == '$' && !isAcquired[x][y]) {
				isAcquired[x][y] = true;
				curCnt++;
			} else if ('a' <= arr[x][y] && arr[x][y] <= 'z') {
				setKey(arr[x][y]);
			}
			
			for (int i = 0; i < 4; i++) {
				int nx = x + dx[i], ny = y + dy[i];
				if (!isInRange(nx, ny) || visited[nx][ny] || arr[nx][ny] == '*') continue;
				if ('A' <= arr[nx][ny] && arr[nx][ny] <= 'Z') {
					if (!canOpenDoor(arr[nx][ny])) continue;
				}
				stack.push(new Integer[] {nx, ny});
				visited[nx][ny] = true;
			}
		}
	}
	
	static void setKey(char c) {
		flagKey |= (1 << (c - 97));
	}
	
	static boolean canOpenDoor(char c) {
		return (flagKey & (1 << (c - 65))) != 0;
	}
	
	static boolean isInRange(int x, int y) {
		return 0 <= x && x < H && 0 <= y && y < W;
	}
}
