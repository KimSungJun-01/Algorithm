class Solution {
    public double solution(int[] arr) {
        double answer = 0;

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        answer = (double) sum / arr.length;

        return answer;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        double result = sol.solution(new int[]{5, 5});
        System.out.println(result);
    }
}