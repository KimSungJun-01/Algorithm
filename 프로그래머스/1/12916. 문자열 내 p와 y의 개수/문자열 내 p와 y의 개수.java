class Solution {
    boolean solution(String s) {
        boolean answer = true;

        String upperString = s.toUpperCase();
        int pCount = 0;
        int yCount = 0;
        for (int i = 0; i < upperString.length(); i++) {
            if (upperString.charAt(i) == 'P') {
                pCount++;
            } else if (upperString.charAt(i) == 'Y') {
                yCount++;
            }
        }

        if (pCount != yCount) answer = false;

        return answer;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        boolean result = sol.solution("Pyy");
        System.out.println(result);
    }
}