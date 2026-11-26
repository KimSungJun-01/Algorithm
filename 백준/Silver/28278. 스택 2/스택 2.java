import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

public class Main {

	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.valueOf(br.readLine());
		List<Integer> stack = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			String line = br.readLine();
			if (line.length() == 1) {
				int number = Integer.valueOf(line);
				switch(number) {
				case 2:
					bw.write(String.valueOf(pop(stack)));
					bw.newLine();
					break;
				case 3:
					bw.write(String.valueOf(size(stack)));
					bw.newLine();
					break;
				case 4:
					bw.write(String.valueOf(isEmpty(stack)));
					bw.newLine();
					break;
				case 5:
					bw.write(String.valueOf(print(stack)));
					bw.newLine();
					break;
				}
			} else {
				String longLine[] = line.split(" ");
				push(stack, Integer.valueOf(longLine[1]));
			}
		}
		bw.flush();
		bw.close();
	}
	
	public static void push(List stack, int x) {
		stack.add(x);
	}
	
	public static int pop(List stack) {
		if (stack.size() > 0) {
			int pop = (int)stack.get(stack.size() - 1);
			stack.remove(stack.size() - 1);
			return pop;
		} else {
			return -1;
		}
	}
	
	public static int size(List stack) {
		return stack.size();
	}
	
	public static int isEmpty(List stack) {
		if (stack.size() > 0) {
			return 0;
		} else {
			return 1;
		}
	}
	
	public static int print(List stack) {
		if (stack.size() > 0) {
			return (int)stack.get(stack.size() - 1);
		} else {
			return -1;
		}
	}
}