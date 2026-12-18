import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution {
    public long solution(long n) {
        long answer = 0;

        String number = String.valueOf(n);
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < number.length(); i++) {
            list.add(Character.getNumericValue(number.charAt(i)));
        }
        Collections.sort(list, Collections.reverseOrder());

        String temp = "";
        for (int i = 0; i < list.size(); i++) {
            temp += list.get(i);
        }
        answer = Long.parseLong(temp);
        return answer;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        long result = sol.solution(118372);
        System.out.println(result);
    }
}