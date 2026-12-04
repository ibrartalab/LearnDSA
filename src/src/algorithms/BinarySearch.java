package algorithms;

public class BinarySearch {
    static void main(String[] args) {
        /*
        Binary search is the fastest searching algorithm which search in an array to find a target
        in O(log n) time. its happens because binary search require the input should be sorted in asc order.
        therefore, its divide the array half each time, which generaly make it half each time.
         */
        int[] nums = {2, 5, 8, 12, 16, 23, 38, 45, 56, 72};
        int target = 16;
        System.out.println(search(nums,target));

        // Extra test cases
        System.out.println(search(new int[]{2,5,8,12,16,23,38},23));
        System.out.println(search(new int[]{2,5,8,12,16,23,38},2));
        System.out.println(search(new int[]{2,5,8,12,16,23,38},38));
        System.out.println(search(new int[]{2,5,8,12,16,23,38},10));
        System.out.println(search(new int[]{5},5));
        System.out.println(search(new int[]{5},10));
        System.out.println(search(new int[]{},5));
        // Testing recursive binary search
        int[] nums2 = {2, 5, 8, 12, 16, 23, 38, 45, 56, 72};
        int target2 = 16;
        System.out.println(recursiveSearch(nums2,target2,0,nums2.length-1));
    }
    // Its takes two params int[] array(nums) and int target
    private static int search(int[] nums,int target){
        // Validate the array, if its null throw exception
        if(nums == null) throw new IllegalArgumentException("Array(nums) can not be null");
        // initialize left and right pointers
        int left = 0;
        int right = nums.length-1;
        while (left <= right){
            // this is the main calculation of the binary search algorithm
            // in which everytime we calculate a new mid and then compare it with target
            int mid = left + (right-left)/2;
            // if the target match simply return the mid
            if (nums[mid] == target){
                return mid;
            }
            // if the element on mid is lesser than move the left pointer ahead, else then
            // move the right pointer one backward.
            if(nums[mid] < target){
                left = mid + 1;
            }else {
                right = mid - 1;
            }
        }
        // if there is no such element equals to target then return -1
        return -1;
    }
    // The recursive version of the BinarySearch algorithm
    private static int recursiveSearch(int[] nums,int target,int left,int right){
        // Base case
        if(left > right) return - 1;
        // get the middle index to find the middle element
        int mid = left + (right-left)/2;
        if(nums[mid] == target) return mid;
        if(nums[mid] < target){
            recursiveSearch(nums,target,mid+1,right);
        }
        return recursiveSearch(nums,target,left,mid-1);
    }
}
