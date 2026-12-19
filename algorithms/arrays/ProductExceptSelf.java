package algorithms.arrays;

public class ProductExceptSelf {
    public static void main(String[] args){
        int arr[] = {1,2,3,4};
        int [] prefix = new int[arr.length];
        int [] ans = new int[arr.length];
        prefix[0] = ans[0] = ans[arr.length-1]= 1;
        for(int i=1;i<arr.length;i++){
            ans[i] = ans[i-1] * arr[i-1];
        }
        for(int i = arr.length-2; i>=0;i--){
            ans[i] = ans[i+1] * arr[i+1];
        }
       for (int k:ans){
           System.out.println(k);
       }
    }
}
