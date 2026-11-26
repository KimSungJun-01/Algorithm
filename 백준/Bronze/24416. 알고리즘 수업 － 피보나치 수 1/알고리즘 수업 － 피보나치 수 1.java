import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Main {
	
	public static int f[];
	public static void main(String[] args) throws NumberFormatException, IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.valueOf(br.readLine());
		f = new int[n + 1];
		
		int fibCount = 0;
		int fibonacciCount = 0;
		bw.write(String.valueOf(fib(n, fibCount) + " " + fibonacci(n, fibonacciCount)));
		
		bw.flush();
		bw.close();
	}
	
	public static int fib(int n, int count) {
		if (n == 1 || n == 2) {
			count++;
			return count;
		} else {
			return (fib(n - 1, count) + fib(n - 2, count));
		}
	}
	
	public static int fibonacci(int n, int count) {
		f[1] = 1;
		f[2] = 1;
		for(int i = 3; i <= n; i++) {
			count++;
			f[i] = f[i - 1] + f[i - 2];
		}
		
		return count;
	}
}