class Solution {
    public int solution(int a, int b, int n) {
        int answer = 0;
        
        while (n >= a) {
            int q = n / a; // 몫
            int r = n % a; // 나머지
            answer += q * b;
            n = q * b + r;
        }
        
        return answer;
    }
}