class Solution {
    public int solution(int n) {
        int answer = 0;
        
        String number = Integer.toString(n, 3);
        StringBuffer str = new StringBuffer(number);
        String reverseNumber = str.reverse().toString();
        
        return Integer.parseInt(reverseNumber, 3);
    }
}