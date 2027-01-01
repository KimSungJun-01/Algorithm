class Solution {
    public String[] solution(int n, int[] arr1, int[] arr2) {
        String[] answer = new String[n];

        char[][] map = new char[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                map[i][j] = '0';
            }
        }

        for (int i = 0; i < n; i++) {
            String line1 = Integer.toString(arr1[i], 2);
            for (int j = 0; j < line1.length(); j++) {
                if (line1.charAt(j) == '1') {
                    map[i][j + (n - line1.length())] = '1';
                }
            }
            String line2 = Integer.toString(arr2[i], 2);
            for (int j = 0; j < line2.length(); j++) {
                if (line2.charAt(j) == '1') {
                    map[i][j + (n - line2.length())] = '1';
                }
            }
        }

        for (int i = 0; i < map.length; i++) {
            String line = "";
            for (int j = 0; j < map[i].length; j++) {
                if (map[i][j] == '1') {
                    line += "#";
                } else {
                    line += " ";
                }
            }
            answer[i] = line;
        }

        return answer;
    }
}