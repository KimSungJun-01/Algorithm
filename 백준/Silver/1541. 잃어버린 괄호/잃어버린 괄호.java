import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        String input = br.readLine();

        // 숫자만 추출
        String[] numbers = input.split("\\+|-");
        // 0으로 시작하는 수 0 제거
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = numbers[i].replaceAll("^0+", "");
        }
        // 기호 추출
        List<Character> operators = new ArrayList<>();
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == '-' || input.charAt(i) == '+') {
                operators.add(input.charAt(i));
            }
        }

        int i = 1;
        int j = 0;
        int result = Integer.parseInt(numbers[0]);

        while (i < numbers.length) {
            if (operators.get(j) == '-') {
                int sum = Integer.parseInt(numbers[i]);
                i++;
                j++;
                if (i >= numbers.length) {
                    result -= sum;
                    break;
                }
                while (j < operators.size() && operators.get(j) != '-') {
                    sum += Integer.parseInt(numbers[i]);
                    j++;
                    i++;
                }
                result -= sum;
            } else {
                result += Integer.parseInt(numbers[i]);
                i++;
                j++;
            }
        }

        bw.write(String.valueOf(result));
        bw.flush();
        bw.close();
    }
}
