class Solution {
    public int[] solution(int[] arr, int k) {
        int[] answer = new int[k];
        int index = 0;
        boolean flag;
        
        for(int i = 0; i < answer.length; i++) {
            answer[i] = -1;
        }
        
        for(int i = 0; i < arr.length; i++) {
            flag = true;
            
            for(int t = 0; t < answer.length; t++){
                if (answer[t] == arr[i]){
                    flag = false;
                    break;
                }
            }
            
            if (flag == true && index < answer.length) {
                answer[index] = arr[i];
                index++;
                
            }
        }
        
        return answer;
    }
}