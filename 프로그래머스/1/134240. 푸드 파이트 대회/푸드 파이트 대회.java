class Solution {
    public String solution(int[] food) {
        String answer = "";
        
        for (int i = 1; i < food.length; i++) {
            int count = food[i] / 2;
            while (count > 0) {
                answer += i;
                count--;
            }
        }
        
        String reversed = new StringBuilder(answer).reverse().toString();
        answer = answer + "0" + reversed;
        
        return answer;
    }
}