import java.util.Scanner;

public class HeapSort {
    static void BuildHeap(int[] arr, int size){
        for (int i = (size/2)-1; i >=0; i--) {
            heapifymax(arr,size,i);
        }
    }
    static void heapifymax(int[] arr, int size, int i){
        int largest=i;
        int left=2*i+1;
        int right=2*i+2;

        if(left<size && arr[left]>arr[largest])
            largest=left;
        if(right<size && arr[right]>arr[largest])
            largest=right;
        if(largest!=i){
            int swap=arr[i];
            arr[i]=arr[largest];
            arr[largest]=swap;
            heapifymax(arr, size, largest);
        }
    }
//    static void heapifymin(int[] arr, int size, int i){
//        int smallest=i;
//        int left=2*i+1;
//        int right=2*i+2;
//
//        if(left<size && arr[left]<arr[smallest])
//            smallest=left;
//        if(right<size && arr[right]<arr[smallest])
//            smallest=right;
//        if(smallest!=i) {
//            int swap = arr[i];
//            arr[i] = arr[smallest];
//            arr[smallest] = swap;
//            heapifymax(arr, size, smallest);
//        }
//    }
    static int insert(int[] arr, int size, int key){
        size=size+1;
        arr[size-1]=key;
        heapifyUp();
        return size;
    }
    static void heapifyUp(){

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int size= sc.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter the array elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();
        }
        System.out.println("Max heap is:");
        BuildHeap(arr,size);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
