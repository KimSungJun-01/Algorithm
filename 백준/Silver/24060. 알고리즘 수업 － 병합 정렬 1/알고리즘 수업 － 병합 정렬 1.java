import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Main {
	
	public static int sorted[];
	public static int count = 0;
	public static int result = -1;
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		int n = Integer.valueOf(st.nextToken());
		int k = Integer.valueOf(st.nextToken());
		int A[] = new int[n];
		
		st = new StringTokenizer(br.readLine());
		for(int i = 0; i < n; i++) {
			A[i] = Integer.valueOf(st.nextToken());
		}
		
		merge_sort(A, k);
		
		if(result == -1) {
			bw.write("-1");
		} else {
			bw.write(String.valueOf(result));
		}
		
		bw.flush();
		bw.close();
	}
	
	public static void merge_sort(int a[], int k) {
		
		sorted = new int[a.length];
		merge_sort(a, 0, a.length - 1, k);
		sorted = null;
	}
	
	public static void merge_sort(int a[], int left, int right, int k) {
		
		if(left == right) {
			return;
		}
		
		int mid = (left + right) / 2;
		
		merge_sort(a, left, mid, k);
		merge_sort(a, mid + 1, right, k);
		
		merge(a, left, mid, right, k);
	}
	
	public static void merge(int a[], int left, int mid, int right, int k) {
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
			count++;
			if(count == k) {
				result = sorted[i];
			}
		}
	}
}