package stack.Assignment.Practice;

import java.util.HashMap;

public class countfreqofeach {
    static void main() {
        int[] arr={1,23,45,67,87,45,23,1,67};
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }

        for(int key:map.keySet()){
            System.out.println(key+" :"+map.get(key));
        }
    }
}
