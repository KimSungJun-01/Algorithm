import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

public class Main {
	
	public static int sorted[];
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.valueOf(br.readLine());
		int X[] = new int[n];
		
		// X좌표 입력받기
		StringTokenizer st = new StringTokenizer(br.readLine());
		for(int i = 0; i < n; i++) {
			X[i] = Integer.valueOf(st.nextToken());
		}
		
		// 중복되는 좌표 값 제거 후 서로다른 좌표만 남기기
		Set<Integer> seperate = new HashSet<>();
		for(int i = 0; i < X.length; i++) {
			seperate.add(X[i]);
		}
		
		int seperateX[] = new int[seperate.size()];
		Iterator<Integer> iter = seperate.iterator();
		int j = 0;
		while(iter.hasNext()) {
			seperateX[j++] = iter.next();
		}
		
		// 서로다른 좌표 오름차순으로 정렬
		merge_sort(seperateX);
		
		Map<Integer, Integer> map = new HashMap<>();
		for(int i = 0; i < seperateX.length; i++) {
			map.put(seperateX[i], i);
		}
		
		for(int i = 0; i < X.length; i++) {
			bw.write(String.valueOf(map.get(X[i]) + " "));
		}
		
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