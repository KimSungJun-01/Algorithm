import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.reflect.Member;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Word {
	String word;
	int count;
	
	Word(String word, int count) {
		this.word = word;
		this.count = count;
	}
}

public class Main {
	
	public static Word sorted[];
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		int n = Integer.valueOf(st.nextToken());
		int m = Integer.valueOf(st.nextToken());
		
		Map<String, Integer> words = new HashMap<>();
		Set<String> keys = words.keySet();
		
		// 단어 입력받기
		for(int i = 0; i < n; i++) {
			String word = br.readLine();
			
			if(word.length() >= m) { // 길이가 m 이상인 경우
				if(keys.contains(word)) { // 이미 있는 단어일 경우
					int count = words.get(word);
					count++;
					words.put(word, count);
				} else { // 처음 적힌 단어일 경우
					words.put(word, 1);
				}
			}
		}
		
		// 입력된 단어들 배열에 옮기기
		Word list[] = new Word[words.size()];
		
		Iterator<String> iter = keys.iterator();
		int i = 0;
		while(iter.hasNext()) {
			String key = iter.next();
			
			Word word = new Word(key, words.get(key));
			list[i++] = word;
		}
		
		merge_sort(list);
		
		for(int j = 0; j < list.length; j++) {
			bw.write(list[j].word + "\n");
		}
		
		bw.flush();
		bw.close();
	}
	
	public static void merge_sort(Word a[]) {
		
		sorted = new Word[a.length];
		merge_sort(a, 0, a.length - 1);
		sorted = null;
	}
	
	public static void merge_sort(Word a[], int left, int right) {
		
		if(left == right) {
			return;
		}
		
		int mid = (left + right) / 2;
		
		merge_sort(a, left, mid);
		merge_sort(a, mid + 1, right);
		
		merge(a, left, mid, right);
	}
	
	public static void merge(Word a[], int left, int mid, int right) {
		int l = left;
		int r = mid + 1;
		int idx = left;
		
		while(l <= mid && r <= right) {
			
			if(a[l].count > a[r].count) {
				sorted[idx++] = a[l++];
			} else if(a[l].count == a[r].count) {
				if(a[l].word.length() > a[r].word.length()) {
					sorted[idx++] = a[l++];
				} else if(a[l].word.length() == a[r].word.length()) {
					if(a[l].word.compareTo(a[r].word) < 0) {
						sorted[idx++] = a[l++];
					} else {
						sorted[idx++] = a[r++];
					}
				} else {
					sorted[idx++] = a[r++];
				}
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