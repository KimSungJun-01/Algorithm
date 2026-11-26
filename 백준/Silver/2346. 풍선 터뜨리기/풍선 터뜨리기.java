import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.LinkedList;
import java.util.StringTokenizer;

class Balloon {
	int order;
	int paperNumber;
	
	Balloon(int order, int paperNumber) {
		this.order = order;
		this.paperNumber = paperNumber;
	}
}

public class Main {
	
	public static void main(String[] args) throws NumberFormatException, IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int n = Integer.valueOf(br.readLine());
		
		LinkedList<Balloon> balloons = new LinkedList<>();
		StringTokenizer st = new StringTokenizer(br.readLine());
		for(int i = 0; i < n; i++) {
			int paperNumber = Integer.valueOf(st.nextToken());
			balloons.add(new Balloon(i + 1, paperNumber));
		}
		
		int rear = 0;
		while(true) {
			// 해당 풍선 추출
			Balloon balloon = balloons.get(rear);
			bw.write(String.valueOf(balloon.order + " "));
			balloons.remove(rear);
			
			if(balloon.paperNumber > 0) {
				rear += balloon.paperNumber - 1;
			} else {
				rear += balloons.size() - ((-1) * balloon.paperNumber) % balloons.size();
			}
			
			if(balloons.size() > 1) {
				rear %= balloons.size();
			} else {
				bw.write(String.valueOf(balloons.get(0).order));
				break;
			}
		}
		
		bw.flush();
		bw.close();
	}
}