import java.util.Arrays;

class Solution {
    public int solution(int[] arr) {
        int answer = 0;
        int[] newArr;
        
        while (true) {
            newArr = arr.clone();
            
            for(int i = 0; i < newArr.length; i++) {
                if (newArr[i] >= 50 && newArr[i] % 2 == 0) {
                    newArr[i] /= 2;
                } else if (newArr[i] < 50 && newArr[i] % 2 == 1) {
                    newArr[i] *= 2;
                    newArr[i] += 1;
                }
            }   

            if (Arrays.equals(arr, newArr)) {
                break;
            }
             
            answer++; 
            arr = newArr.clone();
        }
        
        return answer;
    }
}