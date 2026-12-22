class Solution {
    public int longestConsecutive(int[] nums) {
        HashMap<Integer, Integer> mpp = new HashMap<>();

        for(int num : nums){
            mpp.put(num, mpp.getOrDefault(num, 0) + 1);
        }

        int longest = 0;

        for(int num : mpp.keySet()){
            if(!mpp.containsKey(num - 1)){
                int current = num;
                int streak = 1;

                while(mpp.containsKey(current + 1)){
                    current++;
                    streak++;
                }
                longest = Math.max(longest, streak);
            }
        }
        return longest;
    }
}
