import java.util.HashMap;

class Solution {
    public int solution(int[] array) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int answer = 0;
        
        for(int i = 0; i < array.length; i++) {
            if (map.containsKey(array[i])) {
                map.put(array[i], map.get(array[i]) + 1);
            } else {
                map.put(array[i], 1);
            }
        }
        
        int max = -1;
        boolean same = false;
            
        for(int key : map.keySet()) {
            if (map.get(key) > max) {
                max = map.get(key);
                answer = key;
                same = false;
            } else if(map.get(key) == max) {
                same = true;
            }
        }
        
        if (same == true) {
            return -1;
        }
        
        return answer;
    }
}