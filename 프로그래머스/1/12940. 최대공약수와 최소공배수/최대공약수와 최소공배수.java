class Solution {
    public int[] solution(int n, int m) {

        int gcd = gcd(n, m);
        int lcm = lcm(n, m);
        int[] answer = {gcd, lcm};

        return answer;
    }

    public int gcd(int n, int m) {
        if (m == 0) return n;
        return gcd(m, n % m);
    }

    public int lcm(int n, int m) {
        return n * m / gcd(n, m);
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] result = sol.solution(3, 12);
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}