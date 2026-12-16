import java.util.HashSet;
import java.util.Set;

class Solution {
    public int solution(int[] elements) {
        int answer = 0;


        Set<Integer> uniqueSums = new HashSet<>();

        for (int size = 1; size <= elements.length; size++) {
            for (int i = 0; i < elements.length; i++) {
                int sum = 0;
                int j = i;
                int count = 0;
                while (count < size) {
                    j %= elements.length;
                    sum += elements[j++];
                    count++;
                }
                uniqueSums.add(sum);

            }
        }

        answer = uniqueSums.size();
        return answer;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] input = {7, 9, 1, 1, 4};
        int result = s.solution(input);
        System.out.println(result);
    }
}
