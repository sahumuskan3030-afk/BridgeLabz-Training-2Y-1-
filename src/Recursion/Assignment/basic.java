package Recursion.Assignment;

public class basic {
    public static void print1(int idx){
        if(idx>10){
            return ;
        }
        System.out.print("print"+idx);
        print(idx+1);

    }

    public static void print(int idx){
        if(idx==0){
            return ;
        }
        print(idx-1);
        System.out.print(idx+" ");
    }
    public static void main(String[] args){

        print(10);
        System.out.println();
        print1(0);

    }

}
