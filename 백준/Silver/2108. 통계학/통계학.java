import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Main {
	
	public static int sorted[];
	public static Number sortedNumbers[];
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.valueOf(br.readLine());
		int numbers[] = new int[n];
		
		for(int i = 0; i < n; i++) {
			numbers[i] = Integer.valueOf(br.readLine());
		}
		
		merge_sort(numbers);
		
		// 1 산술평균
		double sum = 0;
		for(int i = 0;  i < numbers.length; i++) {
			sum += numbers[i];
		}
		int average = (int)Math.round(sum / numbers.length);
		bw.write(String.valueOf(average + "\n"));
		
		// 2. 중앙값
		bw.write(String.valueOf(numbers[(numbers.length - 1) / 2] + "\n"));
		
		// 3. 최빈값
		Map<Integer, Integer> map = new HashMap<>();
		Set<Integer> keys = map.keySet();
		for(int i = 0; i < numbers.length; i++) {
			if(keys.contains(numbers[i])) {
				int count = map.get(numbers[i]);
				count++;
				map.put(numbers[i], count);
			} else {
				map.put(numbers[i], 1);
			}
		}
		
		int max = 0;
		ArrayList<Integer> list = new ArrayList<>();
		Iterator<Integer> iter = keys.iterator();
		while(iter.hasNext()) {
			int key = iter.next();
			
			if(map.get(key) > max) {
				list.clear();
				list.add(key);
				max = map.get(key);
			} else if(map.get(key) == max) {
				list.add(key);
			} else {
				continue;
			}
		}
		
		if(list.size() == 1) {
			bw.write(String.valueOf(list.get(0) + "\n"));
		} else {
			int frequencyNumbers[] = new int[list.size()];
			for(int i = 0; i < list.size(); i++) {
				frequencyNumbers[i] = list.get(i);
			}
			merge_sort(frequencyNumbers);
			
			bw.write(String.valueOf(frequencyNumbers[1] + "\n"));
		}
		
		// 4. 범위
		int range = numbers[numbers.length - 1] - numbers[0];
		bw.write(String.valueOf(range));
		bw.flush();
		bw.close();
	}
	
	public static void merge_sort(int a[]) {
		
		sorted = new int[a.length];
		merge_sort(a, 0, a.length - 1);
		sorted = null;
	}
	
	public static void merge_sort(int a[], int left, int right) {
		
		if(left == right) {
			return;
		}
		
		int mid = (left + right) / 2;
		
		merge_sort(a, left, mid);
		merge_sort(a, mid + 1, right);
		
		merge(a, left, mid, right);
	}
	
	public static void merge(int a[], int left, int mid, int right) {
		int l = left;
		int r = mid + 1;
		int idx = left;
		
		while(l <= mid && r <= right) {
			
			if(a[l] <= a[r]) {
				sorted[idx++] = a[l++];
			} else {
				sorted[idx++] = a[r++];
			}
		}
		
		if(l > mid) {
			while(r <= right) {
				sorted[idx++] = a[r++];
			}
		} else {
			while(l <= mid) {
				sorted[idx++] = a[l++];
			}
		}
		
		for(int i = left; i <= right; i++) {
			a[i] = sorted[i];
		}
	}
}