package leetcode;

public class FindOccurrences {
    static void main(String[] args) {
        /*
        Problem statement: Find the first and last occurrences of an element
        Given an integers array nums and int target.
        return the index of the first occurrence of the target and last.
         */
        int[] nums = {2,4,4,4,4,7,9,12};
        int target = 4;
        // Expected output: first 1 and last 4
//        System.out.println(findFirst(nums,target));
//        System.out.println(findLast(nums,target));
//        System.out.println(countOccurrences(nums,target));
        System.out.println(countOccurrences(new int[]{1,2,2,2,2,3,4,5,5},2));//4
        System.out.println(countOccurrences(new int[]{5,5,5,5},5));//4
        System.out.println(countOccurrences(new int[]{1,2,3,4,5},3));//1
        System.out.println(countOccurrences(new int[]{1,2,3,4,5},8));//0
    }
    // Find the first occurrence
    private static int findFirst(int[] nums,int target){
        if (nums == null) throw new IllegalArgumentException("Array can not be null");
        int left = 0, right = nums.length-1;
        int answer = -1;
        while (left <= right){
            int mid = left + (right-left)/2;
            if(nums[mid] == target){
                answer = mid;
                right = mid-1;
            }else if(nums[mid] < target){
                left = mid +1;
            }else {
                right = mid-1;
            }
        }
        return answer;
    }
    // Find the last occurrence
    private static int findLast(int[] nums,int target){
        if (nums == null) throw new IllegalArgumentException("Array can not be null");
        int left = 0, right = nums.length-1;
        int answer = -1;
        while (left <= right){
            int mid = left + (right-left)/2;
            if(nums[mid] == target){
                answer = mid;
                left = mid+1;
            }else if(nums[mid] < target){
                left = mid +1;
            }else {
                right = mid-1;
            }
        }
        return answer;
    }
    // Count the total occurrences of the target
    private static int countOccurrences(int[] nums,int target){
        int first = findFirst(nums,target);
        int last = findLast(nums,target);
        return first == -1 ? 0 : last - first + 1;
    }
}
