import java.util.*;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt();
		sc.nextLine();
		
		int one = 0, two = 0;
		
		StringTokenizer st = new StringTokenizer(sc.nextLine());
		for (int i = 0; i < N; i++) {
			int n = Integer.parseInt(st.nextToken());
			if (n == 1) one++;
			else two++;
		}
		
		boolean answer = getAnswer(one, two);
		System.out.println(answer ? "Yes" : "No");
		sc.close();
	}
	
	static boolean getAnswer(int one, int two) {
		if (one < two) return false;
		else return (one - two) % 3 == 0;
	}
}
