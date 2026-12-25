import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());
		int minVal = Integer.MAX_VALUE;
		int answer = 0;
		StringTokenizer st = new StringTokenizer(br.readLine());
		for (int i = 0; i < N; i++) {
			int j = Integer.parseInt(st.nextToken());
			if (j < minVal) {
				minVal = j;
				answer = i;
			}
		}
		System.out.println(answer);
	}
}