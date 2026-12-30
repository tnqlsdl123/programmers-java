class Solution {
    public int solution(int[] rank, boolean[] attendance) {
        int score = 1;
        int[] student = new int[3];
        int num = 0;
        
        while(num < 3) {
            for(int i = 0; i < rank.length; i++) {
                if(rank[i] == score) {
                    if (attendance[i]) {
                        student[num] = i;
                        num++;
                    }
                }
            }
            
            score++;
        }
        
        int answer = student[0] * 10000 + student[1] * 100 + student[2];
        
        return answer;
    }
}