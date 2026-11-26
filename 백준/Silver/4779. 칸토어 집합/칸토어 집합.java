import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
	
	public static char line[];
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		String input = "";
		
		while((input = br.readLine()) != null && !input.isEmpty()) {
			int n = Integer.valueOf(input);
			int length = (int)Math.pow(3, n);
			
			line = new char[length];
			
			for(int i = 0; i < line.length; i++) {
				line[i] = '-';
			}
			
			int count = 1;
			cantor(line, line.length, count);
			
			
			for(int i = 0; i < line.length; i++) {
				bw.write(String.valueOf(line[i]));
			}
			
			bw.write("\n");
		}
		
		bw.flush();
		bw.close();
	}
	
	public static void cantor(char line[], int cycle, int count) {
		if(cycle == 1)
			return;
		
		int start = cycle / 3;
		for(int i = 0; i < count; i++) {
			for(int j = start; j < start + cycle / 3; j++) {
				line[j] = ' ';
			}
			start += cycle;
		}
		cycle /= 3;
		count *= 3;
		
		cantor(line, cycle, count);
	}
}