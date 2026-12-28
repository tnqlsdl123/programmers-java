class Solution {
    public int solution(String[] spell, String[] dic) {
        int answer = 2;
        
        for(int i = 0; i < dic.length; i++) {
            for(int t = 0; t < spell.length; t++){
                if(dic[i].contains(spell[t])) {
                    if (t == spell.length - 1) {
                        return 1;
                    }
                    continue;
                } else {
                    break;
                }
            }
        }
        
        return answer;
    }
}