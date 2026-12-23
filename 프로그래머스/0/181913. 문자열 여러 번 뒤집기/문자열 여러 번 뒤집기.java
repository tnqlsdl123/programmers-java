class Solution {
    public String solution(String my_string, int[][] queries) {
        String answer = "";
        
        char[] arr = my_string.toCharArray();
        
        for(int t = 0; t < queries.length; t++) {
            for(int i = 0; i < queries[t][0]; i++) {
                answer += arr[i];
            }
            
            for(int i = queries[t][1]; i >= queries[t][0]; i--) {
                answer += arr[i];    
            }
            
            for(int i = queries[t][1] + 1; i < arr.length; i++) {
                answer += arr[i];
            }
            
            arr = answer.toCharArray();
            answer = "";
        }
        
        for(char s : arr) {
            answer += s;
        }
        
        return answer;
    }
}