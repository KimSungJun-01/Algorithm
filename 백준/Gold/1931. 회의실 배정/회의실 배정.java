import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(br.readLine());
        int meetings[][] = new int[n][2];
        StringTokenizer st;
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            // 시작 시간
            meetings[i][0] = Integer.parseInt(st.nextToken());
            // 종료 시간
            meetings[i][1] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(meetings, (a, b) -> {
            if (a[1] != b[1]) return Integer.compare(a[1], b[1]);
            return Integer.compare(a[0], b[0]);
        });

        int count = 1;
        int i = 0;
        int j = 1;
        while (true) {
            if (meetings[i][1] <= meetings[j][0]) {
                count++;
                i = j;
            }
            j++;
            if (j == n) break;
        }

        bw.write(String.valueOf(count));
        bw.flush();
        bw.close();
    }
}
