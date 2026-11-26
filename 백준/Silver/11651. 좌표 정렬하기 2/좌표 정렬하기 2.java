import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.StringTokenizer;

public class Main {

	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.valueOf(br.readLine());
		
		int array[][] = new int[n][2];
		
		for (int i = 0; i < n; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			array[i][0] = Integer.valueOf(st.nextToken());
			array[i][1] = Integer.valueOf(st.nextToken());
		}
		
		Arrays.sort(array, new Comparator<int[]>() {
			@Override
			public int compare(int o1[], int o2[]) {
				if(o1[1] == o2[1]) {
					return o1[0] - o2[0];
				} else {
					return o1[1] - o2[1];
				}
			}
		});
		
		for (int i = 0; i < n; i++) {
			bw.write(String.valueOf(array[i][0] + " " + array[i][1]) + "\n");
		}
		
		bw.flush();
		bw.close();
	}

}