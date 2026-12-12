// 피자먹고 싶다
import java.util.*;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a1 = sc.nextInt();
		int p1 = sc.nextInt();
		int r1 = sc.nextInt();
		int p2 = sc.nextInt();
		System.out.println((double) a1 / p1 > (Math.PI * r1 * r1) / p2 ? "Slice of pizza" : "Whole pizza");
		sc.close();
	}
}
