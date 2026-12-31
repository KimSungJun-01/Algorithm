import java.util.*;

class Solution {
    public String solution(String[] cards1, String[] cards2, String[] goal) {
        String answer = "Yes";
        
        List<String> arr1 = new ArrayList<>(List.of(cards1));
        List<String> arr2 = new ArrayList<>(List.of(cards2));
        
        for (int i = 0; i < goal.length; i++) {
            if (arr1.size() > 0) {
                if (goal[i].equals(arr1.get(0))) {
                    arr1.remove(0);
                    continue;
                }
            } if (arr2.size() > 0) {
                if (goal[i].equals(arr2.get(0))) {
                    arr2.remove(0);
                    continue;
                } else {
                    answer = "No";
                    break;
                }
            } else {
                answer = "No";
                break;
            }
        }
        
        return answer;
    }
}