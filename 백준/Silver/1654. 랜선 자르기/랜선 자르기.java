import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());

        // 이미 가지고 있는 랜선의 개수 k
        int k = Integer.parseInt(st.nextToken());

        // 필요한 랜선의 개수 n
        int n = Integer.parseInt(st.nextToken());

        // 각 랜선의 길이
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            list.add(Integer.parseInt(br.readLine()));
        }

        // 최솟값 랜선
        int max = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            if (max < list.get(i)) {
                max = list.get(i);
            }
        }

        long answer = 0;
        long start = 1;
        long end = max;
        while (start <= end) {
            long count = 0;
            long mid = (start + end) / 2;
            for (int i = 0; i < list.size(); i++) {
                count += list.get(i) / mid;
            }
            if (count >= n) {
                answer = mid;
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        bw.write(String.valueOf(answer));
        bw.flush();
        bw.close();
    }
}
