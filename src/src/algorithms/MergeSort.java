package algorithms;

public class MergeSort {
    static void main(String[] args) {
        /*
        The central idea: Divide and Conquer
        Merge Sort uses a strategy called divide and conquer.

        It has three stages:
        1. Divide: Break a large problem into smaller problems.
        2. Conquer: Solve the smaller problems.
        3. Combine: Combine their results to solve the original problem.
         */
        int[] nums1 = {12, 7, 9, 3, 15, 4};
        sort(nums1);
        print(nums1);
        int[] nums2 = {8,3,5,4,7,6,1,2};
        sort(nums2);
        print(nums2);
        int[] nums3 = {5,5,2,2,1};
        sort(nums3);
        print(nums3);
        int[] nums4 = {-8,-3,-12,-5};
        sort(nums4);
        print(nums4);
        int[] nums5 = {1};
        sort(nums5);
        print(nums5);
        int[] nums6 = {};
        sort(nums6);
        print(nums6);
    }
    // This is a public facing method, although we make it private for now
    // but you could make it public so others can simply call it and pass array of nums.
    private static void sort(int[] nums){
        // since this method only need these initials pointers which help
        // the merge sort method(mSort)
        int left = 0;
        int right = nums.length-1;
        // call the merge sort method to handle all the rest of the stuffs
        // dividing and merging all the subarrays together.
        mSort(nums,left,right);
    }
    // This is the first step of the mergesort algorithm, which takes the input
    // array and the initials pointers left and right, to divide the arrays recursively
    // into subarrays until we reached where each subarray contains one element.
    private static void mSort(int[] nums,int left,int right){
        // Base case: if we reached to the point where the subarray contain only one element
        // or no such element we need to return from there.
        if(left >= right) return;
        // calculate the mid-position of the array, such that we can divide the array
        // recursively.
        int mid = left + (right-left)/2;
        // Recursive case:
        // call once for the left part to equally divide
        // call second time for the right part
        mSort(nums,left,mid);
        mSort(nums,mid+1,right);
        // then call the merge method to combines both sorted parts together.
        merge(nums,left,mid,right);
    }
    // This is the second and third steps of the merge sort algorithm.
    // which compares each small part (subarray) and sort them, then combines(merge) them
    // together into a single once.
    private static void merge(int[] nums,int left,int mid,int right){
        // For reserving the original array elements position for later comparisons
        // we need to separate temporary arrays to hold the elements of left part and right.
        int[] lArray = new int[mid-left+1];
        int[] rArray = new int[right-mid];
        // copying elements into temporary arrays.
        for (int i = 0; i < lArray.length; i++) {
            lArray[i] = nums[left+i];
        }
        for (int j = 0; j < rArray.length; j++) {
            rArray[j] = nums[mid+1+j];
        }
        // compare and merge
        int i = 0, j = 0, k = left;
        while (i < lArray.length && j < rArray.length){
            if(lArray[i] <= rArray[j]){
                nums[k] = lArray[i];
                i++;
            }else {
                nums[k] = rArray[j];
                j++;
            }
            k++;
        }
        // copying remaining from the left array.
        while (i < lArray.length){
            nums[k] = lArray[i];
            i++;
            k++;
        }
        // copying remaining from the left array.
        while (j < rArray.length){
            nums[k] = rArray[j];
            j++;
            k++;
        }
    }
    // This is a simple helper method to print the output
    private static void print(int[] nums){
        for (int num:nums) System.out.print(num + " ");
        System.out.println();
    }
}
