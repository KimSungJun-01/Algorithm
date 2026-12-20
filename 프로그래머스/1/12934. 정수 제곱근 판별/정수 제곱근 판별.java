class Solution {
    public long solution(long n) {
        long answer = 0;

        for (int i = 1; i <= Math.sqrt(n); i++) {
            if (i == Math.sqrt(n)) {
                answer = (long) Math.pow(i + 1, 2);
                break;
            }
        }

        if (answer == 0) answer = -1;

        return answer;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        long result = sol.solution(3);
        System.out.println(result);
    }
}