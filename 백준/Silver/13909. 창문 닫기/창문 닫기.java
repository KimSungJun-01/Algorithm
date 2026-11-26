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
		
		int openWindowCount = 0;
		
		for(int i = 1; (i * i) <= n; i++) {
			openWindowCount++;
		}
		
		bw.write(String.valueOf(openWindowCount));
		bw.flush();
		bw.close();
	}
	
}