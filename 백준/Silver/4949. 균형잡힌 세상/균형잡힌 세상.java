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
		
		List<String> bracket = new ArrayList<>();
		
		while (true) {
			boolean perfect = true;
			String sentance = br.readLine();
			if (sentance.equals(".")) {
				break;
			}
			for (int i = 0; i < sentance.length(); i++) {
				if (sentance.charAt(i) == '(' || sentance.charAt(i) == '[') { // '(' '[' 인 경우
					bracket.add(String.valueOf(sentance.charAt(i)));
				} else if (sentance.charAt(i) == ')') { // ')' 인 경우
					if (bracket.size() > 0 && bracket.get(bracket.size() - 1).equals("(")) {
						bracket.remove(bracket.size() - 1);
					} else {
						perfect = false;
						break;
					}
				} else if (sentance.charAt(i) == ']') { // ']' 인 경우
					if (bracket.size() > 0 && bracket.get(bracket.size() - 1).equals("[")) {
						bracket.remove(bracket.size() - 1);
					} else {
						perfect = false;
						break;
					}
				}
			}
			if (bracket.size() == 0 && perfect == true && sentance.charAt(sentance.length() - 1) == '.') {
				bw.write("yes");
				bw.newLine();
			} else {
				bw.write("no");
				bw.newLine();
			}
			bracket.clear();
		}
		bw.flush();
		bw.close();
	}
}