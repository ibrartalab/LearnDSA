package algorithms;

public class QuickSort {
    static void main(String[] args) {
        int[] n1 = {8,3,1,7,0,10,2};
        sort(n1);
        print(n1);
    }
    // This is a public facing method, although we make it private for now
    // but you could make it public so others can simply call it and pass array of nums.
    private static void sort(int[] nums){
        if(nums == null) throw new IllegalArgumentException("Array(nums) can not be null");
        // since this method only need these initials pointers which help
        // the quick sort method(quickSort)
        int left = 0;
        int right = nums.length-1;
        quickSort(nums,left,right);
    }
    private static void quickSort(int[] nums,int left,int right){
        // base case
        if (left >= right){
            return;
        }
        // the pivot index return by the partition method
        int pivotIndex = partition(nums,left,right);
        // recursive calls
        quickSort(nums,left,pivotIndex-1);
        quickSort(nums,pivotIndex+1,right);
    }
    // This method will make the partitions based on the pivot
    // and sort each partition
    private static int partition(int[] nums,int left,int right){
        int pivot = nums[right];
        int i = left-1;
        for (int j = left; j < right; j++) {
            if (nums[j] <= pivot){
                i++;
                swap(nums,i,j);
            }
        }
        swap(nums,i+1,right);
        return i+1;
    }
    // This method will sort each partitions
    private static void swap(int[] nums,int left,int right){
        int temp = nums[left];
        nums[left] = nums[right];
        nums[right] = temp;
    }
    // A helper method to print arrays element
    private static void print(int[] nums){
        for (int num:nums) System.out.print(num + " ");
        System.out.println();
    }
}
