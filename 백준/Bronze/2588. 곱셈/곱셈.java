import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int number1 = Integer.parseInt(br.readLine());
        String number2 = br.readLine();

        int number3 = number1 * Character.getNumericValue(number2.charAt(2));
        int number4 = number1 * Character.getNumericValue(number2.charAt(1));
        int number5 = number1 * Character.getNumericValue(number2.charAt(0));

        int number6 = number3 + (10 * number4) + (100 * number5);

        bw.write(String.valueOf(number3) + "\n");
        bw.write(String.valueOf(number4) + "\n");
        bw.write(String.valueOf(number5) + "\n");
        bw.write(String.valueOf(number6) + "\n");

        bw.flush();
        bw.close();
    }
}