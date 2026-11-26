import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Main {
	
	public static void main(String[] args) throws NumberFormatException, IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int n = Integer.valueOf(st.nextToken());
		int m = Integer.valueOf(st.nextToken());
		
		// 크기가 (n + 1) x (n + 1) 인 2차원 표 생성
		int array[][] = new int[n + 1][n + 1];
		
		// 표에 값 넣기
		for(int i = 1; i <= n; i++) {
			st = new StringTokenizer(br.readLine());
			for(int j = 1; j <= n; j++) {
				array[i][j] = Integer.valueOf(st.nextToken());
			}
		}
		
		// 해당 칸부터 array[1][1]까지의 사각형의 누적합 표 생성
		int prefix_sum[][] = new int[n + 1][n + 1];
		
		// 누적합 계산
		// [n][1]에 값 넣기
		for(int i = 1; i <= n; i++) {
			prefix_sum[i][1] = array[i][1];
		}
		
		// 각 행별로 누적합 계산
		for(int i = 1; i <= n; i++) {
			for(int j = 1; j <= n; j++) {
				prefix_sum[i][j] = prefix_sum[i][j - 1] + array[i][j];
			}
		}
		
		// 각 열별로 누적합 계산
		for(int i = 1; i <= n; i++) {
			for(int j = 1; j <= n; j++) {
				prefix_sum[j][i] += prefix_sum[j - 1][i];
			}
		}
		
		for(int i = 0; i < m; i++) {
			st = new StringTokenizer(br.readLine());
			
			int x1 = Integer.valueOf(st.nextToken());
			int y1 = Integer.valueOf(st.nextToken());
			
			int x2 = Integer.valueOf(st.nextToken());
			int y2 = Integer.valueOf(st.nextToken());
			
			int a = prefix_sum[x2][y2];
			
			int b = prefix_sum[x2][y1 - 1];
			
			int c = prefix_sum[x1 - 1][y2];
			
			int d = prefix_sum[x1 - 1][y1 - 1];
			
			int result = a - (b + c) + d;
			
			bw.write(String.valueOf(result + "\n"));
		}
		
		bw.flush();
		bw.close();
	}
	
}