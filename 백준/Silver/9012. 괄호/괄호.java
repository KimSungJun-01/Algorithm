import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

public class Main {
	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		int t = Integer.valueOf(br.readLine());
		List<String> stacks = new ArrayList<>();
		for (int i = 0; i < t; i++) {
			String brackets = br.readLine();
			boolean vps  = true;
			for (int j = 0; j < brackets.length(); j++) {
				if (brackets.charAt(j) == '(') { // 여는 괄호일 경우
					stacks.add("(");
				} else { // 닫는 괄호일 경우
					if (stacks.size() > 0) { // 스택에 여는 괄호가 들어있는 경우
						stacks.remove(stacks.size() - 1);
					} else { // 스택에 여는 괄호가 들어있지 않는 경우
						vps = false;
						break;
					}
				}
			}
			if (stacks.size() == 0 && vps == true) {
				bw.write("YES");
				bw.newLine();
			} else {
				bw.write("NO");
				bw.newLine();
			}
			stacks.clear();
		}
		bw.flush();
		bw.close();
	}
}