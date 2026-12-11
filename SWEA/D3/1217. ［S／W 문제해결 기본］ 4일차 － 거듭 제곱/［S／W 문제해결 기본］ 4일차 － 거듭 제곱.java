import java.util.Scanner;

public class Solution {
	static int N, M;
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = 10;
		
        for (int t = 1; t <= T; t++) {
        	sc.nextInt();
        	N = sc.nextInt();
        	M = sc.nextInt();
        	System.out.println("#" + t + " " + func(M));
        }
        sc.close();
	}
	
	static int func(int cnt) {
		if (cnt == 1) return N;
		return N * func(cnt-1);
	}
}
