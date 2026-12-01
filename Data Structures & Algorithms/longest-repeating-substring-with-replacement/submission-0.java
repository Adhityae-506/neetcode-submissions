class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0, right = 0;
        int maxLen = 0, maxFreq = 0;
        HashMap<Character, Integer> mpp = new HashMap<>();

        for(right = 0; right < s.length(); right++){
            char curr = s.charAt(right);
            mpp.put(curr, mpp.getOrDefault(curr, 0) + 1);
            maxFreq = Math.max(maxFreq, mpp.get(curr));
            if((right - left + 1) - maxFreq > k){
                char letter = s.charAt(left);
                mpp.put(letter, mpp.get(letter) - 1);
                left++;
            }
            maxLen = Math.max(right - left + 1, maxLen);
        }
        return maxLen;
    }
}
