import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());
		int[] X1 = new int[N];
		int[] Y1 = new int[N];
		int[] X2 = new int[N];
		int[] Y2 = new int[N];
		
		for (int i = 0; i < N; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			X1[i] = Integer.parseInt(st.nextToken());
			Y1[i] = Integer.parseInt(st.nextToken());
		}
		for (int i = 0; i < N; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			X2[i] = Integer.parseInt(st.nextToken());
			Y2[i] = Integer.parseInt(st.nextToken());
		}
		
		int dX = getMin(X2) - getMin(X1);
		int dY = getMin(Y2) - getMin(Y1);
		
		System.out.println(dX + " " + dY);
		br.close();
	}
	
	static int getMin(int[] arr) {
		int res = Integer.MAX_VALUE;
		for (int i = 0; i < arr.length; i++) {
			res = Math.min(res, arr[i]);
		}
		return res;
	}
}
