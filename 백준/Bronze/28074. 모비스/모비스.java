import java.util.*;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		String[] arr = {"M", "O", "B", "I", "S"};
		boolean answer = true;
		for (int i = 0; i < 5; i++) {
			if (!s.contains(arr[i])) {
				answer = false;
				break;
			}
		}
		System.out.println(answer ? "YES" : "NO");
		sc.close();
	}
}
