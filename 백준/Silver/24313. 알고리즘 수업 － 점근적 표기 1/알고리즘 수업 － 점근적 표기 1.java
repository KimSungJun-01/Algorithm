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
		
		int a[] = new int[2];
		int c;
		int n[] = new int[1];
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		for(int i = 1; i >= 0; i--) {
			a[i] = Integer.valueOf(st.nextToken());
		}
		
		c = Integer.valueOf(br.readLine());
		n[0] = Integer.valueOf(br.readLine());
		
		if(a[1] == c) { // 기울기가 같은 경우
			if(a[0] >= 0) {
				bw.write("0");
			} else {
				bw.write("1");
			}
		} else { // 기울기가 같지 않은 경우
			double node = (-1 * a[0]) / (a[1] - c);
			
			if(a[0] > 0) { // y절편이 양수인 경우
				if(a[1] >= c) {
					bw.write("0");
				} else {
					if(n[0] >= node) {
						bw.write("1");
					} else {
						bw.write("0");
					}
				}
			} else { // y절편이 음수인 경우
				if(a[1] <= c) {
					bw.write("1");
				} else {
					bw.write("0");
				}
			}
		}
		
		
		bw.flush();
		bw.close();
	}
}