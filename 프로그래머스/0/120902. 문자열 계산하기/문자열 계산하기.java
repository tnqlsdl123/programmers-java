class Solution {
    public int solution(String my_string) {
        int answer = 0;
        
        String[] math = my_string.split(" ");
        int num1 = Integer.parseInt(math[0]);
        int num2;
        answer = num1;
        
        for(int i = 1; i < math.length; i += 2){
            num2 = Integer.parseInt(math[i + 1]);
                                        
            if (math[i].equals("+")) {
                answer += num2;
            } else {
                answer -= num2;
            }
        }
        
        return answer;
    }
}