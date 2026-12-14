class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;

        int[] merged = new int[m + n];
        int i = 0, j = 0, ctr = 0;

        while(i < m && j < n){
            if(nums1[i] < nums2[j]){
                merged[ctr++] = nums1[i++];
            }
            else{
                merged[ctr++] = nums2[j++];
            }
        }

        while(i < m){
            merged[ctr++] = nums1[i++];
        }
        while(j < n){
            merged[ctr++] = nums2[j++];
        }
        double median = 0;
        int len = m + n;
        if(len % 2 == 1){
            return merged[len/2];
        }
        else{
            int l1 = (len/2) - 1;
            int l2 = (len/2);
            median = (merged[l1] + merged[l2])/2.0;
        }
        return median;
    }
}
