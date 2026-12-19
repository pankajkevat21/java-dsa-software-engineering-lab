package algorithms.arrays;

public class RecursiveArrayPrinter {
    static int printArray(int[] RecursiveArrayPrinter,int idx){
        if(idx== RecursiveArrayPrinter.length-1){
            System.out.print(RecursiveArrayPrinter[idx]);
            return 0;
        }
        System.out.print(RecursiveArrayPrinter[idx]+" ");
        return printArray(RecursiveArrayPrinter,idx+1);
    }
    public static void main(String[] args){
        int arey[] = {3,6,72,5,8};
        int arr2[]= {1,2,3,4,5,6,7,8};
        printArray(arey,0);
        System.out.println();
        printArray(arr2,0);
    }
}
