import java.util.ArrayList;

class Solution {
    public int[] solution(int[] arr) {
        ArrayList<Integer> list = new ArrayList<>();
        int i = 0;
        
        while (i < arr.length) {
            
            if (list.size() == 0) {
                list.add(arr[i]);
                i++;
                
            } else if (list.size() > 0 && list.get(list.size() - 1) < arr[i]) {
                list.add(arr[i]);
                i++;
                
            } else if (list.size() > 0 && list.get(list.size() - 1) >= arr[i]){
                list.remove(list.size() - 1);
            }
        }
        
        int[] stk = new int[list.size()];
        
        for(int t = 0; t < list.size(); t++) {
            stk[t] = list.get(t);
        }
        
        return stk;
    }
}