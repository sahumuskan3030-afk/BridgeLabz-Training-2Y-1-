package stack.Assignment.Practice;

import java.util.HashSet;

public class findDuplicate {
    static void main() {
        int[] arr={1,2,3,4,1,2};
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<arr.length;i++){
            if(set.contains(arr[i])){
                System.out.println(arr[i]);
            }else{
                set.add(arr[i]);
            }
        }


    }
}
