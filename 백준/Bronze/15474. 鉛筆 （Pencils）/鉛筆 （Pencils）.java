import java.util.*;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt();
		int A = sc.nextInt();
		int B = sc.nextInt();
		int C = sc.nextInt();
		int D = sc.nextInt();
		int X = (int) (Math.ceil((double) N / A) * B);
		int Y = (int) (Math.ceil((double) N / C) * D);
		System.out.println(Math.min(X, Y));
		sc.close();
	}
}
