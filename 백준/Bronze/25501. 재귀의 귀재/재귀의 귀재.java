import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;

public class Main {
	
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int t = Integer.valueOf(br.readLine());
		
		for (int i = 0; i < t; i++) {
			String s = br.readLine();
			int count = 0;
			
			bw.write(String.valueOf(isPalindrome(s, count).get(0) + " " + isPalindrome(s, count).get(1)));
			bw.newLine();
		}
		
		bw.flush();
		bw.close();
	}
	
	public static ArrayList<Integer> recursion(String s, int i, int r, int count) {
		count++;
		if (i >= r) {
			ArrayList<Integer> result = new ArrayList<>();
			result.add(1);
			result.add(count);
			return result;
		} else if(s.charAt(i) != s.charAt(r)) {
			ArrayList<Integer> result = new ArrayList<>();
			result.add(0);
			result.add(count);
			return result;
		} else {
			return recursion(s, i + 1, r - 1, count);
		}
	}
	
	public static ArrayList<Integer> isPalindrome(String s, int count) {
		return recursion(s, 0, s.length() - 1, count);
	}
}