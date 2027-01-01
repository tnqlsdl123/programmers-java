class Solution {
    public int[] solution(int l, int r) {
        String num = "";
        int count = 0;
        boolean tf = true;
        
        for(int i = l; i <= r; i++) {
            num = String.valueOf(i);
            tf = true;
            
            for(int t = 0; t < num.length(); t++) {
                if(num.charAt(t) == '0' || num.charAt(t) == '5') {
                    continue;
                } else {
                    tf = false;
                    break;
                }
            }
            
            if (tf){
                count++;
            }
        }
        
        int[] answer;
        
        if(count == 0) {
            answer = new int[1];
            answer[0] = -1;
            return answer;
        } else {
            answer = new int[count];
        }
        
        count = 0;
        tf = true;
        
        for(int i = l; i <= r; i++) {
            num = String.valueOf(i);
            tf = true;
            
            for(int t = 0; t < num.length(); t++) {
                if(num.charAt(t) == '0' || num.charAt(t) == '5') {
                    continue;
                } else {
                    tf = false;
                    break;
                }
            }
            
            if(tf){
                answer[count] = i;
                count++;
            }
        }
        
        return answer;
    }
}