package stack.Assignment.Practice;

import java.util.HashMap;

public class findfirstreapetingcharcter {
    static void main() {
        String s="abcccbefba";
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        for(Character key:map.keySet()){
            if(map.get(key)>1){
                System.out.println(key);
                break;
            }
        }
    }
}
