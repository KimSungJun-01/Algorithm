class Solution {
    public String solution(int num) {
        String answer = "";

        if (num % 2 == 0) {
            answer = "Even";
        } else {
            answer = "Odd";
        }

        return answer;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        String result = s.solution(4);
        System.out.println(result);
    }
}