class Solution {
    public boolean solution(int x) {
        boolean answer = true;

        String input = String.valueOf(x);

        int sum = 0;
        for (int i = 0; i < input.length(); i++) {
            sum += Character.getNumericValue(input.charAt(i));
        }

        if (x % sum != 0) {
            answer = false;
        }

        return answer;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        boolean result = solution.solution(11);
        System.out.println(result);
    }
}