class Solution {
    public String solution(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ' ') {
                count = 0;
                continue;
            } else {
                if (count % 2 == 0) {
                    s = s.substring(0, i) + Character.toUpperCase(s.charAt(i)) + s.substring(i + 1);
                } else {
                    s = s.substring(0, i) + Character.toLowerCase(s.charAt(i)) + s.substring(i + 1);
                }
                count++;
            }
        }

        return s;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        String str = "try hello world";
        System.out.println(s.solution(str));
    }
}