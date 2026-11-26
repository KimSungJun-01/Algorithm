import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.LinkedList;
import java.util.StringTokenizer;

public class Main {
	
	public static void main(String[] args) throws NumberFormatException, IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		// 첫번째 줄
		int n = Integer.valueOf(br.readLine());
		
		// 두번째 줄
		int A[] = new int[n];
		StringTokenizer st = new StringTokenizer(br.readLine());
		for(int i = 0; i < n; i++) {
			A[i] = Integer.valueOf(st.nextToken());
		}
		
		// 세번째 줄
		LinkedList<Integer> B = new LinkedList<>();
		st = new StringTokenizer(br.readLine());
		int trash;
		for(int i = 0; i < n; i++) {
			if(A[i] == 0) {
				B.add(Integer.valueOf(st.nextToken()));
			} else {
				trash = Integer.valueOf(st.nextToken());
			}
		}
		
		// 네번재 줄
		int m = Integer.valueOf(br.readLine());
		
		// 다섯번째 줄
		int C[] = new int[m];
		st = new StringTokenizer(br.readLine());
		for(int i = 0; i < m; i++) {
			C[i] = Integer.valueOf(st.nextToken());
		}
		
		for(int i = 0; i < C.length; i++) {
			int result = C[i];
			
			B.addFirst(result);
			result = B.getLast();
			B.removeLast();
			
			bw.write(String.valueOf(result + " "));
		}
		
		bw.flush();
		bw.close();
	}
	
}