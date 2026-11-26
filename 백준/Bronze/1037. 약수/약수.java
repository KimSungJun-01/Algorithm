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
		
		int n = Integer.valueOf(br.readLine());
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		LinkedList<Integer> array = new LinkedList<>();
		for(int i = 0; i < n; i++) {
			array.add(Integer.valueOf(st.nextToken()));
		}
		
		int min = array.get(0);
		int max = array.get(0);
		
		for(int i = 1; i < n; i++) {
			if(array.get(i) > max) {
				max = array.get(i);
			}
			
			if(array.get(i) < min) {
				min = array.get(i);
			}
		}
		
		
		bw.write(String.valueOf(min * max));
		bw.flush();
		bw.close();
	}
}