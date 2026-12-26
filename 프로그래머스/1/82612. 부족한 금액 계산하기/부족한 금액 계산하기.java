class Solution {
    public long solution(int price, int money, int count) {
        long answer = 0;

        long totalCost = 0;
        for (int i = 1; i <= count; i++) {
            totalCost += price * i;
        }

        if (money < totalCost) {
            answer = totalCost - money;
        } else {
            answer = 0;
        }

        return answer;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.solution(3, 20, 4));
    }
}