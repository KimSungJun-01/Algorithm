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
		
		int n = Integer.valueOf(br.readLine());
		
		// 가로수가 심어진 위치
		ArrayList<Integer> trees = new ArrayList<>();
		
		for(int i = 0; i < n; i++) {
			trees.add(Integer.valueOf(br.readLine()));
		}
		
		// 가로수 사이의 거리
		ArrayList<Integer> distances = new ArrayList<>();
		
		for(int i = 0; i < trees.size() - 1; i++) {
			distances.add(trees.get(i + 1) - trees.get(i));
		}
		
		// 가로수 사이의 거리 중 최대공약수
		int gcd = gcd(distances);
		
		// 가로수 사이에 심는 가로수 개수
		ArrayList<Integer> plusTrees = new ArrayList<>();
		
		for(int i = 0; i < distances.size(); i++) {
			plusTrees.add(distances.get(i) / gcd - 1);
		}
		
		// 각 사이의 가로수 심는 개수 합
		int sum = 0;
		for(int i = 0; i < plusTrees.size(); i++) {
			sum += plusTrees.get(i);
		}
		
		bw.write(String.valueOf(sum));
		
		bw.flush();
		bw.close();
	}
	
	public static int gcd(int a, int b) {
		if(b == 0)
			return a;
		return gcd(b, a % b);
	}
	
	public static int gcd(ArrayList<Integer> arr) {
		int result = arr.get(0);
		
		for(int i = 1; i < arr.size(); i++) {
			result = gcd(result, arr.get(i));
		}
		
		return result;
	}
}