import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.LinkedList;
import java.util.StringTokenizer;

public class Main {
	
	public static LinkedList<Integer> circleQueue = new LinkedList<>();
	public static void main(String[] args) throws NumberFormatException, IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		int n = Integer.valueOf(st.nextToken());
		int k = Integer.valueOf(st.nextToken());
		
		LinkedList<Integer> circle = new LinkedList<>();
		for(int i = 1; i <= n; i++) {
			circle.add(i);
		}
		
		int result[] = new int[circle.size()];
		
		int i = 0;
		int count = 0;
		while(circle.size() > 0) {
			count += k - 1;
			if(count > circle.size() - 1) {
				count %= circle.size();
			}
			
			result[i] = circle.get(count);
			i++;
			circle.remove(count);
		};
		
		bw.write("<");
		for(int j = 0; j < result.length - 1; j++) {
			bw.write(String.valueOf(result[j] + ", "));
		}
		bw.write(String.valueOf(result[result.length - 1] + ">"));
		bw.flush();
		bw.close();
	}
}