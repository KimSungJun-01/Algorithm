class Solution {
    public String solution(String s, int n) {
        String answer = "";
        
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ' ') {
                answer += " ";
                continue;
            }
            if (s.charAt(i) <= 90) { // 대문자
                if (s.charAt(i) + n > 90) { // 대문자 Z를 넘어갈 경우
                    answer += (char) (s.charAt(i) + n - 26);
                } else { // 대문자 Z를 넘지 않을 경우
                    answer += (char) (s.charAt(i) + n);
                }
            } else { // 소문자
                if (s.charAt(i) + n > 122) { // 소문자 z를 넘어갈 경우
                    answer += (char) (s.charAt(i) + n - 26);
                } else { // 소문자 z를 넘지 않을 경우
                    answer += (char) (s.charAt(i) + n);
                }
            }
        }
        
        return answer;
    }
}