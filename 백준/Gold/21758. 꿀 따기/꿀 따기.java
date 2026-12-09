import java.util.*;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt();
		int[] arr = new int[N];
		for (int i = 0; i < N; i++) {
			arr[i] = sc.nextInt();
		}
		
		int[] sum = new int[N];
		sum[0] = arr[0];
		for (int i = 1; i < N; i++) {
			sum[i] = arr[i] + sum[i-1];
		}
		
		int answer = Integer.MIN_VALUE;
		for (int i = 1; i < N-1; i++) {
			int cur = sum[N-1] - arr[0] - arr[i]
					+ sum[N-1] - sum[i];
			answer = Math.max(answer, cur);
		}
		for (int i = 1; i < N-1; i++) {
			int cur = sum[N-2] - arr[i]
					+ sum[i-1];
			answer = Math.max(answer, cur);
		}
		for (int i = 1; i < N-1; i++) {
			int cur = sum[i]
					+ sum[N-2] - sum[i-1]
					- arr[0];
			answer = Math.max(answer, cur);
		}
		
		System.out.println(answer);
		sc.close();
	}
}
