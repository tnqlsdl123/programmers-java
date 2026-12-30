class Solution {
    public int solution(int n) {
        int answer = 1;
        int num = 0;
        
        for(int i = 1; i <= n; i++) {
            num++; 
            
            while(true){
                if (num % 3 == 0 || String.valueOf(num).contains("3")) {
                    num++;
                } else {
                    break;
                }
            }
        }
        
        return num;
    }
}