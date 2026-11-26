import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
	
	public static void main(String[] args) throws NumberFormatException, IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		long n = Integer.valueOf(br.readLine());
		
		bw.write(String.valueOf(((n*n*n) - 3*n*n + 2*n) / 6 + "\n"));
		bw.write("3");
		
		bw.flush();
		bw.close();
	}
}