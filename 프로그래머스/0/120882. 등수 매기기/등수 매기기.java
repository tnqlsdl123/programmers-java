class Solution {
    public int[] solution(int[][] score) {
        int[] answer = new int[score.length];
        int[] avg = new int[score.length];
        
        for(int i = 0; i < score.length; i++) {
            avg[i] = score[i][0] + score[i][1];
        }
        
        int count = 0;
        
        for(int i = 0; i < score.length; i++) {
            count = 0;
            
            for(int t = 0; t < score.length; t++) {
                if (avg[i] < avg[t]) {
                    count++;
                }
            }
            
            answer[i] = count + 1;
        }
        
        return answer;
    }
}