import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.LinkedList;
import java.util.StringTokenizer;

public class Main {
	
	public static LinkedList<Integer> queue = new LinkedList<>();
	
	public static void main(String[] args) throws NumberFormatException, IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.valueOf(br.readLine());
		
		for(int i = 0; i < n; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			
			String word = st.nextToken();
			Integer x = 0;
			
			if(word.equals("push")) {
				x = Integer.valueOf(st.nextToken());
			}
			
			switch(word) {
			case "push":
				push(x);
				break;
			case "pop":
				bw.write(String.valueOf(pop()));
				bw.newLine();
				break;
			case "size":
				bw.write(String.valueOf(size()));
				bw.newLine();
				break;
			case "empty":
				bw.write(String.valueOf(empty()));
				bw.newLine();
				break;
			case "front":
				bw.write(String.valueOf(front()));
				bw.newLine();
				break;
			case "back":
				bw.write(String.valueOf(back()));
				bw.newLine();
				break;
			}
		}
		bw.flush();
		bw.close();
	}
	
	public static void push(Integer x) {
		queue.add(x);
	}
	
	public static Integer pop() {
		int len = queue.size();
		
		if(len == 0) {
			return -1;
		}
		
		return(queue.remove(0));
	}
	
	public static Integer size() {
		return queue.size();
	}
	
	public static Integer empty() {
		int len = queue.size();
		
		if(len == 0) {
			return 1;
		} else {
			return 0;
		}
	}
	
	public static Integer front() {
		int len = queue.size();
		
		if(len == 0) {
			return -1;
		}
		
		return queue.get(0);
	}
	
	public static Integer back() {
		int len = queue.size();
		
		if(len == 0) {
			return -1;
		}
		
		return queue.get(queue.size() - 1);
	}
}