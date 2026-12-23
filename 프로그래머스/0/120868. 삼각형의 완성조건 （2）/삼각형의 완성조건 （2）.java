class Solution {
    public int solution(int[] sides) {
        int answer = 0;
        int longer = sides[0] >= sides[1] ? sides[0] : sides[1];
        int shorter = sides[0] <= sides[1] ? sides[0] : sides[1];
        
        for(int i = longer - shorter; i < longer; i++) {
            answer++;
        }
        
        for (int i = longer + 1; i < longer + shorter; i++) {
            answer++;
        }
        
        return answer;
    }
}