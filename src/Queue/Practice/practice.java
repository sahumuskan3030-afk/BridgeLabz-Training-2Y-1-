package Queue.Practice;

public class practice {
    public static void move(int[] nums){

        int idx=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                nums[idx]=nums[i];
                idx++;
            }
        }

        while(idx<nums.length){
            nums[idx]=0;
            idx++;
        }

        
        for(int j=0;j<nums.length;j++){
            System.out.print(nums[j]+" ");
        }
    }
    static void main() {
        int[] nums={0,1,0,0,3,1,2};
        move(nums);
    }
}
