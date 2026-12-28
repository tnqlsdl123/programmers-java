class Solution {
    public int[] solution(String[] keyinput, int[] board) {
        int[] answer = new int[2];
        int maxX = (board[0] - 1) / 2;
        int maxY = (board[1] - 1) / 2;
        
        for(String s : keyinput) {
            if (s.equals("up")) {
                if (answer[1] < maxY) {
                    answer[1]++;
                } 
            } else if (s.equals("down")) {
                if (answer[1] > 0 - maxY) {
                    answer[1]--;
                }
            } else if (s.equals("left")) {
                if (answer [0] > 0 - maxX) {
                    answer[0]--;
                }
            } else if (s.equals("right")){
                if(answer[0] < maxX) {
                    answer[0]++;
                }             }
        }
        
        return answer;
    }
}