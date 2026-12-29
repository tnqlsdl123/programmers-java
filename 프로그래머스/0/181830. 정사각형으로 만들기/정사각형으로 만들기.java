class Solution {
    public int[][] solution(int[][] arr) {
        int[][] answer = new int[0][0];
        
        int height = arr.length;
        int width = arr[0].length;
        int diff = 0;
        
        if (height > width) {
            diff = height - width;
            answer = new int[arr.length][arr[0].length + diff];
            
            for(int i = 0; i < arr.length; i++) {
                for(int t = 0; t < arr[0].length; t++) {
                    answer[i][t] = arr[i][t];
                }
            }
        } else if (height == width) {
            answer = new int[arr.length][arr[0].length];
            
            for(int i = 0; i < arr.length; i++) {
                for (int t = 0; t < arr[0].length; t++) {
                    answer[i][t] = arr[i][t];
                }
            }
        } else {
            diff = width - height;
            answer = new int[arr.length + diff][arr[0].length];
            
            for(int i = 0; i < arr.length; i++) {
                for(int t = 0; t < arr[0].length; t++) {
                    answer[i][t] = arr[i][t];
                }
            }
        }
        
        return answer;
    }
}