class Solution {
    public int[] solution(int num, int total) {
        int[] answer = new int[num];
        int sum = 0;
        
        for(int i = 1; i < answer.length; i++) {
            sum += i;
        }
        
        total -= sum;
        total /= num;
        
        for(int i = 0; i < answer.length; i++) {
            answer[i]= total + i;
        }
        
        return answer;
    }
}