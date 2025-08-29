//Name: Sonawane Vaishnavi Deepak
//Class: SY-B (S3)
//Roll.No: 127

import java.util.Scanner;

public class Heap {
    static void buildMinHeap(int[] arr, int size) {
        for (int i = (size / 2) - 1; i >= 0; i--) {
            minHeapify(arr, size, i);
        }
    }

    static void buildMaxHeap(int[] arr, int size) {
        for (int i = (size / 2) - 1; i >= 0; i--) {
            maxHeapify(arr, size, i);
        }
    }

    static void minHeapify(int[] arr, int size, int i) {
        int smallest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        if (left < size && arr[left] < arr[smallest]) {
            smallest = left;
        }
        if (right < size && arr[right] < arr[smallest]) {
            smallest = right;
        }
        if (smallest != i) {
            int swap = arr[i];
            arr[i] = arr[smallest];
            arr[smallest] = swap;
            minHeapify(arr, size, smallest);
        }
    }

    static void maxHeapify(int[] arr, int size, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        if (left < size && arr[left] > arr[largest]) {
            largest = left;
        }
        if (right < size && arr[right] > arr[largest]) {
            largest = right;
        }
        if (largest != i) {
            int swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;
            maxHeapify(arr, size, largest);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter the array elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Choose: 1. Min-Heap, 2. Max-Heap");
        int choice = sc.nextInt();

        if (choice == 1) {
            buildMinHeap(arr, size);
            System.out.println("Min heap is:");
        } else {
            buildMaxHeap(arr, size);
            System.out.println("Max heap is:");
        }

        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
