class Solution {
    public String solution(int q, int r, String code) {
        String answer = "";
        
        String[] listCode = new String[code.length()];
        
        for(int i = 0; i < code.length(); i++){
            listCode[i] = code.charAt(i) + "";
        }
        
        for(int i = 0; i < listCode.length; i++) {
            String str = i % q == r ? listCode[i] : "";
            answer += str;
        }
        
        return answer;
    }
}