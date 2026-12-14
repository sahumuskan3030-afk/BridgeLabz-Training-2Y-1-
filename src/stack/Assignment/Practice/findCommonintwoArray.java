package stack.Assignment.Practice;

import java.util.HashSet;

public class findCommonintwoArray {
    static void main() {
        int[] arr1={1,2,3,4,5,4};
        int[] arr2={4,5,6,7};
        HashSet<Integer> set1=new HashSet<>();
        HashSet<Integer> set2=new HashSet<>();
        for(int i=0;i<arr1.length;i++){
            set1.add(arr1[i]);
        }

        for(int i=0;i<arr2.length;i++){
            if(set1.contains(arr2[i])){
                System.out.println(arr2[i]);
            }else{
                set2.add(arr2[i]);
            }
        }
    }
}
