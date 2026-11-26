import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {

	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.valueOf(br.readLine());
		
		int array[] = new int[n];
		int counting[] = new int [10001];
		int result[] = new int[n];
		
		// n개의 수 입력 받기
		for (int i = 0; i < n; i++) {
			array[i] = Integer.valueOf(br.readLine());
		}
		
		// array 배열을 순회하면서 해당하는 수에 맞는 counting배열의 index값 1씩 증가
		for (int i = 0; i < array.length; i++) {
			counting[array[i]]++;
		}
		
		// counting 배열 인덱스 값 누적합으로 변경
		for (int i = 1; i < counting.length; i++) {
			counting[i] += counting[i - 1];
		}
		
		for (int i = 0; i < array.length; i++) {
			int countingIndex = array[i];
			counting[countingIndex]--;
			
			int resultIndex = counting[countingIndex];
			result[resultIndex] = countingIndex;
		}
		
		for (int i = 0; i < result.length; i++) {
			bw.write(String.valueOf(result[i]) + "\n");
		}
		
		bw.flush();
	}
}