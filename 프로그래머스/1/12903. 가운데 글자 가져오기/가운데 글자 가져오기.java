class Solution {
    public String solution(String s) {
        String answer = "";

        if (s.length() % 2 == 0) { // 단어 길이가 짝수
            answer = s.charAt(s.length() / 2 - 1) + "" + s.charAt(s.length() / 2);
        } else { // 단어 길이가 홀수
            answer = s.charAt(s.length() / 2) + "";
        }

        return answer;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        String result = sol.solution("qwer");
        System.out.println(result);
    }
}