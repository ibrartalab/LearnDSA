package leetcode;

public class FindFirstOccurrence {
    static void main(String[] args) {
        /*
        Problem statement: leetcode-28
        Given two strings needle and haystack, return the index of the first occurrence of needle in haystack,
        or -1 if needle is not part of haystack.

        Example:
        Input: haystack = "sadbutsad", needle = "sad"
        Output: 0
        Explanation: "sad" occurs at index 0 and 6.
        The first occurrence is at index 0, so we return 0.
         */
        System.out.println(findFOccurrence("sdbutsad","sad")); // 5
        System.out.println(findFOccurrence("leetcode","leeto")); // -1
    }
    // fixed size sliding window
    private static int findFOccurrence(String haystack,String needle){
        int n = haystack.length();
        int m = needle.length();
        if(m > n) return -1;
        for (int i = 0; i <= n-m; i++) {
            int j = 0;
            while (j <= m-1 && haystack.charAt(i+j) == needle.charAt(j)){
                j++;
            }
            if(j == m) return i;
        }
        return -1;
    }
}
