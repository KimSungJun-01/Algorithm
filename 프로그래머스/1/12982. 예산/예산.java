import java.util.Arrays;

class Solution {
    public int solution(int[] d, int budget) {
        int answer = 0;

        Arrays.sort(d);
        int sum = 0;
        for (int i = 0; i < d.length; i++) {
            if (sum + d[i] > budget) break;
            sum += d[i];
            answer++;
        }

        return answer;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int result = s.solution(new int[]{2, 2, 3, 3}, 9);
        System.out.println(result);
    }
}