package stack.Assignment.Practice;

import java.util.HashMap;

public class fndAnagram {
    static void main() {
        String s="listen";
        String t="kilent";
        HashMap<Character,Integer> map=new HashMap<>();
        if(s.length()!=t.length()){
            System.out.println("not anagram");
            return;
        }
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        for(int i=0;i<t.length();i++){
            char ch=t.charAt(i);
            if(!map.containsKey(ch)||map.get(ch)==0) {
                System.out.println("not anagram");
                return;
            }
                map.put(ch,map.get(ch)-1);

        }

                System.out.println("anagram");
            }

}
