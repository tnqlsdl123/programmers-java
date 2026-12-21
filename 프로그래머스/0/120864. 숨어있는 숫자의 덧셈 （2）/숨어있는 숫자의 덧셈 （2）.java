class Solution {
    public int solution(String my_string) {
        int answer = 0;
        
        String[] str = my_string.split("[^0-9]+");
        
        for (String s : str) {
            if (s.isEmpty()) {
                continue;
            }
            
            int a = Integer.parseInt(s);
            answer += a;
        }
        
        return answer;
    }
}