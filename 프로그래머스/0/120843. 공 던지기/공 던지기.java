class Solution {
    public int solution(int[] numbers, int k) {
        int answer = 0;
        int num = 1;
        
        for(int i = 1; i < k; i++) {
            num += 2;
        }
        
        answer = numbers[(num - 1) % numbers.length];
        
        return answer;
    }
}