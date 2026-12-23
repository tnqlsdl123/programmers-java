class Solution {
    public int[] solution(int[] arr, int[][] queries) {
        int[] answer = new int[queries.length];
        
        
        for(int t = 0; t < queries.length; t++) {
            int num = -1;
            
            for(int i = queries[t][0]; i <= queries[t][1]; i++) {
                if (arr[i] > queries[t][2]) {
                    if(num == -1) {
                        num = arr[i];
                    } else {
                        if (num > arr[i]) {
                            num = arr[i];
                        }
                    }
                }
            }
            
            answer[t] = num;
        }
        
        return answer;
    }
}