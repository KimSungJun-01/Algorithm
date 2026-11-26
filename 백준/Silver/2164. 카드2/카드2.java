import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.LinkedList;

public class Main {
	
	public static void main(String[] args) throws NumberFormatException, IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		LinkedList<Integer> deck = new LinkedList<>();
		
		int n = Integer.valueOf(br.readLine());
		
		for(int i = 1; i <= n; i++) {
			deck.add(i);
		}
		
		while(deck.size() > 1) {
			deck.removeFirst();
			int temp = deck.getFirst();
			deck.removeFirst();
			deck.addLast(temp);
		}
		
		bw.write(String.valueOf(deck.getFirst()));
		
		bw.flush();
		bw.close();
	}
	
}