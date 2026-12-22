class Solution {
    public String[] solution(String[] str_list) {
        String[] answer;
        int num = 0;
        int tf = 0;
        
        for(int i = 0; i < str_list.length; i++) {
            if (str_list[i].equals("l") || str_list[i].equals("r")) {
                break;
            } else {
                tf++;
            }
        }
        
        if (tf == str_list.length) {
            return answer = new String[0];
        }
        
        while(true) {
            if (str_list[num].equals("l")) {
                answer = new String[num];
                for(int i = 0; i < num; i++) {
                    answer[i] = str_list[i];
                }
                break;
                
            } else if (str_list[num].equals("r")) {
                answer = new String[str_list.length - num - 1];
                int count = 0;
                for (int i = num + 1; i < str_list.length; i++) {
                    answer[count] = str_list[i];
                    count++;
                }
                break;
                
            } else {
                num++;
            }
        }
        
        return answer;
    }
}