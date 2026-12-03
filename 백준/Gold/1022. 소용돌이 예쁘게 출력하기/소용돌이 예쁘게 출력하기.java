import java.util.*;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int r1 = sc.nextInt();
		int c1 = sc.nextInt();
		int r2 = sc.nextInt();
		int c2 = sc.nextInt();
		
		int R = r2 - r1 + 1;
		int C = c2 - c1 + 1;
		int[][] arr = new int[R][C];
		int maxVal = 0;
		
		for (int r = r1; r <= r2; r++) {
            for (int c = c1; c <= c2; c++) {
                arr[r - r1][c - c1] = getValue(r, c);
                maxVal = Math.max(maxVal, arr[r - r1][c - c1]);
            }
        }
		
		int L = String.valueOf(maxVal).length();
		for (int i = 0; i < R; i++) {
			for (int j = 0; j < C-1; j++) {
				System.out.print(String.format("%" + L + "d ", arr[i][j]));
			}
			System.out.println(String.format("%" + L + "d", arr[i][C-1]));
		}
		
		sc.close();
	}
	
	static int getValue(int r, int c) {
        int m = Math.max(Math.abs(c), Math.abs(r));
        if (m == 0) return 1;
        
        int max = (2 * m + 1) * (2 * m + 1);
        if (r == m) {
            return max - (m - c);
        } else if (c == -m) {
            return max - 2 * m - (m - r);
        } else if (r == -m) {
            return max - 4 * m - (c + m);
        } else {
            return max - 6 * m - (r + m);
        }
    }
}
