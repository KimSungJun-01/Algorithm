import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
	
	public static void main(String[] args) throws NumberFormatException, IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.valueOf(br.readLine());
		
		bw.write(String.valueOf((int)Math.pow(2, n) - 1 + "\n"));
		
		hanoi_tower(n, 1, 2, 3, bw);
		
		bw.flush();
		bw.close();
	}
	
	public static void hanoi_tower(int n, int from, int tmp, int to, BufferedWriter bw) throws IOException {
		if(n == 1) {
			bw.write(String.valueOf(from + " " + to + "\n"));
		} else {
			hanoi_tower(n - 1, from, to, tmp, bw);
			bw.write(String.valueOf(from + " " + to + "\n"));
			hanoi_tower(n - 1, tmp, from, to, bw);
		}
	}
}