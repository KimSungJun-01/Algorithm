class Solution {
    public String solution(String phone_number) {
        String answer = "";

        for (int i = 0; i < phone_number.length() - 4; i++) {
            answer += "*";
        }

        for (int i = phone_number.length() - 4; i < phone_number.length(); i++) {
            answer += phone_number.charAt(i);
        }

        return answer;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        String result = s.solution("027778888");
        System.out.println(result);
    }
}