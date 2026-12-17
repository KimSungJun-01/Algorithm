class Solution {
    public long solution(int a, int b) {
        long answer = 0;

        int start, end;
        if (a > b) {
            start = b;
            end = a;
        } else if (a < b) {
            start = a;
            end = b;
        } else {
            start = a;
            end = a;
        }
        for (int i = start; i <= end; i++) {
            answer += i;
        }

        return answer;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        long result = s.solution(3, 5);
        System.out.println(result);
    }
}
