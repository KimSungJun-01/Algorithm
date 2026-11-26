import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
	
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int x = Integer.valueOf(br.readLine());
		
		switch(x) {
		case 1:
			bw.write("1/1");
			break;
		case 2:
			bw.write("1/2");
			break;
		default:
			int a = 1;
			int b = 2;
			
			int i = 2;
			
			int aPlus = 1;
			int bPlus = -1;
			
			boolean flag = true;
			
			while(i < x) {
				if(flag == true) {
					a += aPlus;
					b += bPlus;
					
					if(a == 1 || b == 1) {
						flag = false;
					}
					i++;
					continue;
				} else {
					if(a == 1) {
						b++;
						aPlus = 1;
						bPlus = -1;
					} else if(b == 1) {
						a++;
						aPlus = -1;
						bPlus = 1;
					}
					i++;
					flag = true;
					continue;
				}
			}
			bw.write(String.valueOf(a + "/" + b));
		}
		
		bw.flush();
		bw.close();
		
	}
}