import java.util.*;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt();
		int answer = 1;
		
		for (int i = 0; i < N; i++) {
			int A = sc.nextInt();
			int B = sc.nextInt();
			if (A < 0 && B > 0) answer += B - A - 1;
			else if (A > 0 && B < 0) answer += B - A + 1;
			else answer += B - A;
		}
		
		if (answer <= 0) answer--;
		System.out.println(answer);
		sc.close();
	}
}
