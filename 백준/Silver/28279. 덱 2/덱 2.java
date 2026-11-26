import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.LinkedList;
import java.util.StringTokenizer;

public class Main {

	public static LinkedList<Integer> deck = new LinkedList<>();
	
	public static void main(String[] args) throws NumberFormatException, IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.valueOf(br.readLine());
		
		for(int i = 0; i < n; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			
			int command = Integer.valueOf(st.nextToken());
			int x = 0;
			
			switch(command) {
			case 1:
				x = Integer.valueOf(st.nextToken());
				insertFront(x);
				break;
			case 2:
				x = Integer.valueOf(st.nextToken());
				insertBack(x);
				break;
			case 3:
				bw.write(String.valueOf(popFront()));
				bw.newLine();
				break;
			case 4:
				bw.write(String.valueOf(popBack()));
				bw.newLine();
				break;
			case 5:
				bw.write(String.valueOf(deckSize()));
				bw.newLine();
				break;
			case 6:
				bw.write(String.valueOf(isEmpty()));
				bw.newLine();
				break;
			case 7:
				bw.write(String.valueOf(printFront()));
				bw.newLine();
				break;
			case 8:
				bw.write(String.valueOf(printBack()));
				bw.newLine();
				break;
			}
		}
		
		bw.flush();
		bw.close();
	}
	
	// 1
	public static void insertFront(int x) {
		deck.addFirst(x);
	}
	
	// 2
	public static void insertBack(int x) {
		deck.add(x);
	}
	
	// 3
	public static int popFront() {
		if(deck.size() == 0) {
			return -1;
		}
		
		return deck.removeFirst();
	}
	
	// 4
	public static int popBack() {
		if(deck.size() == 0) {
			return -1;
		}
		
		return deck.removeLast();
	}
	
	// 5
	public static int deckSize() {
		return deck.size();
	}
	
	// 6
	public static int isEmpty() {
		if(deck.size() == 0) {
			return 1;
		}
		
		return 0;
	}
	
	// 7
	public static int printFront() {
		if(deck.size() == 0) {
			return -1;
		}
		
		return deck.getFirst();
	}
	
	// 8
	public static int printBack() {
		if(deck.size() == 0) {
			return -1;
		}
		
		return deck.getLast();
	}
}