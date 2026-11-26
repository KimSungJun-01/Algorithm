import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

class Member {
	int age;
	String name;
	
	Member(int age, String name) {
		this.age = age;
		this.name = name;
	}
}

public class Main {
	
	public static Member sorted[];
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.valueOf(br.readLine());
		Member members[] = new Member[n];
		for(int i = 0; i < n; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			
			int age = Integer.valueOf(st.nextToken());
			String name = st.nextToken();
			
			members[i] = new Member(age, name);
		}
		
		merge_sort(members);
		
		for(int i = 0; i < members.length; i++) {
			bw.write(String.valueOf(members[i].age +  " " + members[i].name) + "\n");
		}
		
		bw.flush();
		bw.close();
	}
	
	public static void merge_sort(Member a[]) {
		
		sorted = new Member[a.length];
		merge_sort(a, 0, a.length - 1);
		sorted = null;
	}
	
	public static void merge_sort(Member a[], int left, int right) {
		
		if(left == right) {
			return;
		}
		
		int mid = (left + right) / 2;
		
		merge_sort(a, left, mid);
		merge_sort(a, mid + 1, right);
		
		merge(a, left, mid, right);
	}
	
	public static void merge(Member a[], int left, int mid, int right) {
		int l = left;
		int r = mid + 1;
		int idx = left;
		
		while(l <= mid && r <= right) {
			
			if(a[l].age <= a[r].age) {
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