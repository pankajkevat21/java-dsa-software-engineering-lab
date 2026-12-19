package algorithms.search;

import com.sun.security.jgss.GSSUtil;

import java.util.Scanner;

public class BinarySearchAndPalindrome {
    static  int binary_search(int[] arr, int key, int low, int end){
        if(low>end){
            return -1;
        }
        int mid = low+(end-low)/2;
        if(arr[mid]==key){
            return  mid;
        }
        else if(key<arr[mid]){
            return binary_search(arr,key,low,mid-1);
        }
        else {
           return   binary_search(arr,key,mid+1,end);
        }
    }
    static boolean palindrome(String str, int st, int end)
    {
        if(st>=end){
            return true;
        }
        if(str.charAt(st) != str.charAt(end) ){
            return false;
        }
        else{
           return palindrome(str, st+1, end-1);
        }
    }
    public static void main(String[] args){
        String str = "121";
        int arr[] ={10,20,30,40,50,60,70,80};
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a number :");
       int k = binary_search(arr,scan.nextInt(),0,arr.length-1);
       if(k!=-1){
           System.out.println(k);
       }
       else {
           System.out.println("not found");
       }
        System.out.println(palindrome(str,0,str.length()-1));
    }
}
