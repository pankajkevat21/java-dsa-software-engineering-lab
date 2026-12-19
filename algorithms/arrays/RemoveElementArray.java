package algorithms.arrays;

public class RemoveElementArray {
    public static int removeElement(int[] nums, int val) {
        int s=0;
        int f=0;
        for(int i=0;i<nums.length-1;i++){
            if(nums[f]==val){
                f++;
            }
            else {
                if(nums[0]==val){
                    nums[0] = nums[f];
                    s++;
                }
                nums[s] = nums[f];
                s++;
            }
        }
        return s+1;
    }
    public static void main(String[] args){
        int arr[] = {0,1,2,2,3,0,4,2};
        System.out.println(removeElement(arr,2));
    }
}
