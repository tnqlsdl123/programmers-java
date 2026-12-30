class Solution {
    public int solution(int[][] dots) {
        int answer = 0;
        int width;
        int height;
        
        width = dots[1][0] - dots[0][0] != 0 ? dots[1][0] - dots[0][0] : dots[2][0] - dots[1][0];
        width = Math.abs(width);
        height = dots[1][1] - dots[0][1] != 0 ? dots[1][1] - dots[0][1] : dots[2][1] - dots[1][1];
        height = Math.abs(height);
        
        answer = width * height;
        
        return answer;
    }
}