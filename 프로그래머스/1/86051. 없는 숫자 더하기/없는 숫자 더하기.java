class Solution {
    public int solution(int[] numbers) {
        int answer = 0;

        int[] count = new int[10];
        for (int i = 0; i < numbers.length; i++) {
            count[numbers[i]] = 1;
        }

        for (int i = 0; i < count.length; i++) {
            if (count[i] == 0) {
                answer += i;
            }
        }

        return answer;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int result = sol.solution(new int[]{1,2,3,4,6,7,8,0});
        System.out.println(result);
    }
}