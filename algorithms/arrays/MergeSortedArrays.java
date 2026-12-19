package algorithms.arrays;

public class MergeSortedArrays {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;          // nums1 ka last valid element
        int j = n - 1;          // nums2 ka last element
        int k = m + n - 1;      // nums1 ka last position

        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            } else {
                nums1[k] = nums2[j];
                j--;
            }
            k--;
        }

        // Agar nums2 ke elements bache hain
        while (j >= 0) {
            nums1[k] = nums2[j];
            j--;
            k--;
        }

        // nums1 ke bache elements already sahi jagah par hain
    }

    public static void main(String[] args) {
        MergeSortedArrays obj = new MergeSortedArrays();

        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int m = 3;

        int[] nums2 = {2, 5, 6};
        int n = 3;

        obj.merge(nums1, m, nums2, n);

        for (int x : nums1) {
            System.out.print(x + " ");
        }
    }
}