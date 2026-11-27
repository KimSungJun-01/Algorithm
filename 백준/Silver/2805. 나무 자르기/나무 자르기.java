import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());

        // 첫 줄의 나무의 수
        int n = Integer.parseInt(st.nextToken());

        // 상근이가 집으로 가져가려고 하는 나무의 길이
        int m = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        // 나무들의 높이
        int trees[] = new int[n];
        for (int i = 0; i < n; i++) {
            trees[i] = Integer.parseInt(st.nextToken());
        }

        // 가장 높은 나무의 길이
        int max = 0;
        for (int i = 0; i < n; i++) {
            if (trees[i] > max) {
                max = trees[i];
            }
        }

        // 이분 탐색
        int start = 0;
        int end = max;
        int answer = 0;
        while (start <= end) {
            int mid = (start + end) / 2;
            long count = 0;

            // 나무를 자른 길이의 합
            for (int i = 0; i < trees.length; i++) {
                if (trees[i] > mid) {
                    count += trees[i] - mid;
                }
            }

            if (count >= m) {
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
