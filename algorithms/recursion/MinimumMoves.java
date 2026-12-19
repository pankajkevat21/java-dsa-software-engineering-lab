package algorithms.recursion;

public class MinimumMoves {
    public static int minMoves(int arr[]){
        int count =0;
        int i =0;
        while (i<arr.length-1){
            if(arr[i]==arr[i+1]){
                i++;
            }
            else {
                int j= i+1;
                while(j<arr.length){
                    if(arr[j]==arr[i]){
                        int temp = arr[j];
                        arr[j] = arr[j-1];
                        arr[j-1] = temp;
                         count++;
                        break;
                    }
                    else{
                        j++;
                    }
                }
                i++;
            }

        }
        return count;
    }
    public static void main(String[] args) {
        int arr[] = {1,1,1,1,0,1,0,1};
        System.out.println(minMoves(arr));

    }
}
