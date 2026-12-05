class Solution {
    public String minWindow(String s, String t) {
        int left = 0, right = 0;
        int sIndex = -1;
        int minLen = Integer.MAX_VALUE;
        int count = 0;
        HashMap<Character, Integer> mpp = new HashMap<>();

        for (int i = 0; i < t.length(); i++) {
            mpp.put(t.charAt(i), mpp.getOrDefault(t.charAt(i), 0) + 1);
        }

        for (right = 0; right < s.length(); right++) {
            char curr = s.charAt(right);
            if (mpp.containsKey(curr)) {
                if (mpp.getOrDefault(curr, 0) > 0) {
                    count++;
                }
                mpp.put(curr, mpp.getOrDefault(curr, 0) - 1);
            }

            while(count == t.length()){
                int len = right - left + 1;
                if(len < minLen){
                    minLen = len;
                    sIndex = left;
                }
                char letter = s.charAt(left);
                if(mpp.containsKey(letter)){
                    mpp.put(letter, mpp.get(letter) + 1);

                    if(mpp.getOrDefault(letter, 0) > 0){
                        count--;
                    }
                }
                left++;
            }
        }
        if(sIndex == -1){
            return "";
        }
        return s.substring(sIndex, sIndex + minLen);
    }
}
