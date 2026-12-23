import java.util.Arrays;

class Solution {
    public String solution(String s) {
        String answer = "";

        char[] arr = s.toCharArray();
        Arrays.sort(arr);
        answer = new StringBuilder(new String(arr)).reverse().toString();

        return answer;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "Zbcdefg";
        System.out.println(solution.solution(s));
    }
}