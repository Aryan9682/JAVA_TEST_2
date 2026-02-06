package com.test2;
import java.util.Scanner;
public class SecondLargestElement{
    public static int findSecondLargest(int[] arr){
        int largest = arr[0];
        for(int i = 1;i < arr.length;i++){
            if(arr[i] > largest){
                largest = arr[i];
            }
        }
        int secondLargest = Integer.MIN_VALUE;
        for(int i = 0;i < arr.length;i++){
            if(arr[i] != largest && arr[i] > secondLargest){
                secondLargest = arr[i];
            }
        }
        return secondLargest;
    }
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0;i < n;i++){
            arr[i] = sc.nextInt();
        }

        int ans = findSecondLargest(arr);
        System.out.println("Second Largest: " + ans);
    }
}


