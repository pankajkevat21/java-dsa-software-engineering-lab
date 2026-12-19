package algorithms.arrays;

public class MinimumMovesToEqualizeArray {
    public int minMoves(int[] nums) {
        int min = nums[0];
        int moves = 0;

        for (int num : nums) {
            min = Math.min(min, num);
        }

        for (int num : nums) {
            moves += num - min;
        }

        return moves;
    }
    public static void main(String[] args){
        int arr[] = {6,8,4};
        System.out.println();
        System.out.println(new MinimumMovesToEqualizeArray().minMoves(arr));
    }
}
