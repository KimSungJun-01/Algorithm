import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[] solution(int[] arr) {
        List<Integer> list = new ArrayList<>();

        int min = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) min = arr[i];
            list.add(arr[i]);
        }

        list.remove(Integer.valueOf(min));

        int[] answer = new int[list.size()];
        if (list.size() == 0) {
            answer = new int[]{-1};
        } else {
            for (int i = 0; i < list.size(); i++) {
                answer[i] = list.get(i);
            }
        }

        return answer;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] result = s.solution(new int[]{10});
        for (int i : result) {
            System.out.print(i + " ");
        }
    }
}