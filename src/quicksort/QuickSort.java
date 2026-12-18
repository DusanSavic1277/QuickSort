package quicksort;

import java.util.Random;

public class QuickSort {

    public static void main(String[] args) {
        
        Random random = new Random();
        int numbers[] = new int[10];
        
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(101);
        }
        
        System.out.println("Before");
        printArray(numbers);
        
        System.out.println();
        
        quicSort(numbers);
        
        System.out.println("\nAfter");
        printArray(numbers);
        
    }

    private static void printArray(int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
    }

    private static void quicSort(int arr[], int low, int high) {
        
        if(low >= high){
            return;
        }
        
        int pivot = arr[high];
        
        int leftPointer = low;
        int rightPointer = high;
        
        while(leftPointer < rightPointer){
            while(arr[leftPointer] <= pivot && leftPointer < rightPointer){
                leftPointer++;
            }
            while(arr[rightPointer] >= pivot && leftPointer < rightPointer){
                rightPointer--;
            }
            swap(arr, leftPointer, rightPointer);
        }
        
        swap(arr, leftPointer, high);
        
        quicSort(arr, low, leftPointer - 1);
        quicSort(arr, leftPointer + 1, high);
    }
    
    private static void quicSort(int arr[]){
        quicSort(arr, 0, arr.length - 1);
    }
    
    private static void swap(int arr[], int index1, int index2){
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }
    
}