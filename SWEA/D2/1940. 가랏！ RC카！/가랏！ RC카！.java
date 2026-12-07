import java.io.*;
import java.util.*;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(br.readLine());
		
        for (int t = 1; t <= T; t++) {
        	int N = Integer.parseInt(br.readLine());
        	int V = 0, D = 0;
        	int A, B;
        	for (int i = 0; i < N; i++) {
        		StringTokenizer st = new StringTokenizer(br.readLine());
            	A = Integer.parseInt(st.nextToken());
            	if (A != 0) {
            		B = Integer.parseInt(st.nextToken());
                	if (A == 1) {
                		V += B;
                	} else {
                		V -= B;
                		if (V < 0) V = 0;
                	}
            	}
            	D += V;
        	}
        	
        	System.out.println("#" + t + " " + D);
        }
	}
}
