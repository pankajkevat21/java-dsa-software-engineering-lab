package data.structures.hashing;

import java.util.HashMap;


import static java.lang.Math.abs;

public class RotatedArrayBinarySearch {
    public static int search(int[] nums, int target) {
        int st = 0;
        int end = nums.length-1;
        while(st<end){
            int mid = st+(end-st)/2;
            if(nums[mid]==target){
                return mid;
            }
            else if(target<nums[mid] && target<nums[st]){
                st = mid+1;
            }
            else{
               end = mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        int nums[] = {4,5,6,7,0,1,2};
        int target =0;
        System.out.println(search(nums,target));

    }
}
