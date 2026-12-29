class Solution {
    public int solution(String s) {
        int answer = 0;
        
        String result = "";
        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                result += s.charAt(i);
            } else {
                switch (s.charAt(i)) {
                    case 'z':
                        result += "0";
                        i += 3;
                        break;
                    case 'o':
                        result += "1";
                        i += 2;
                        break;
                    case 't':
                        if (s.charAt(i + 1) == 'w') {
                            result += "2";
                            i += 2;
                        } else {
                            result += "3";
                            i += 4;
                        }
                        break;
                    case 'f':
                        if (s.charAt(i + 1) == 'o') {
                            result += "4";
                            i += 3;
                        } else {
                            result += "5";
                            i += 3;
                        }
                        break;
                    case 's':
                        if (s.charAt(i + 1) == 'i') {
                            result += "6";
                            i += 2;
                        } else {
                            result += "7";
                            i += 4;
                        }
                        break;
                    case 'e':
                        result += "8";
                        i += 4;
                        break;
                    case 'n':
                        result += "9";
                        i += 3;
                        break;
                }
            }
        }
        
        answer = Integer.valueOf(result);
        return answer;
    }
}