package algorithms.arrays;

import java.util.HashMap;
public class TwoSum {

static int[] pairsum(int[] arr, int target) {
    HashMap<Integer, Integer> map = new HashMap<>();
    for (int i = 0; i < arr.length; i++) {
        int first = arr[i];
        map.put(first, i);
        int second = target - first;
        if (map.containsKey(second)) {

            return new int[]{map.get(second), i};
        }
    }
    return new int[0];
}
    public static void main(String[] args){

        int arr[] = {2,7,11,15};
        int target =9;
        int result[]  = pairsum(arr,target);
        for (int k: result){
            System.out.println(k);
        }

            }


}
