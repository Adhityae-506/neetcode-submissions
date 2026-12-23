class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] res = new int[nums.length];
        // int ctr = 0;
        // int ptr = 0;
        // while(ptr < nums.length){
        //     int product = 1;
        //     for(int i=0;i<nums.length;i++){
        //         if(ptr != i){
        //             product *= nums[i];
        //         }
        //     }
        //     res[ctr++] = product;
        //     ptr++;
        // }
        // return res;
        int[] pre = new int[nums.length];
        int[] suff = new int[nums.length];

        int product1 = 1;
        for(int i=0;i<nums.length;i++){
            pre[i] = product1;
            product1 *= nums[i];
        }
        int product2 = 1;
        for(int i=nums.length - 1;i>=0;i--){
            suff[i] = product2;
            product2 *= nums[i];
        }
        for(int i=0;i<res.length;i++){
            res[i] = pre[i] * suff[i];
        }
        return res;
    }
}  
