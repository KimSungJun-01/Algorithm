import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        // 도시의 개수
        int n = Integer.parseInt(br.readLine());

        // 도로의 각 길이
        StringTokenizer st = new StringTokenizer(br.readLine());
        List<Integer> roadLengths = new ArrayList<>();
        for (int i = 0; i < n - 1; i++) {
            roadLengths.add(Integer.parseInt(st.nextToken()));
        }

        // 각 도시의 기름 가격
        st = new StringTokenizer(br.readLine());
        List<Integer> fuelPrices = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            fuelPrices.add(Integer.parseInt(st.nextToken()));
        }
        fuelPrices.remove(fuelPrices.size() - 1);

        long answer = 0;
        while(true) {
            long min = Integer.MAX_VALUE;
            int end = 0;
            for (int i = 0; i < fuelPrices.size(); i++) {
                if (fuelPrices.get(i) < min) {
                    min = fuelPrices.get(i);
                    end = i;
                }
            }
            long roadLengthSum = 0;
            for (int i = end; i < roadLengths.size(); i++) {
                roadLengthSum += roadLengths.get(i);
            }
            answer += min * roadLengthSum;
            roadLengths.subList(end, roadLengths.size()).clear();
            fuelPrices.subList(end, fuelPrices.size()).clear();

            if (roadLengths.isEmpty()) {
                break;
            } else if (roadLengths.size() == 1) {
                answer += fuelPrices.get(0) * roadLengths.get(0);
                break;
            }
        }

        bw.write(String.valueOf(answer));
        bw.flush();
        bw.close();
    }
}
