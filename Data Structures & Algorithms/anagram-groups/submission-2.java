class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
    
        // String[] sorted = new String[strs.length];
        // int ctr = 0;
        // for (String s : strs) {
        //     char[] curr = s.toCharArray();
        //     Arrays.sort(curr);
        //     sorted[ctr++] = new String(curr);
        // }
        // // act opst opst act opst aht
        // HashMap<String, List<String>> mpp = new HashMap<>();

        // for(int i=0;i<sorted.length;i++){
        //     List<String> list = mpp.getOrDefault(sorted[i], new ArrayList<>());
        //     list.add(strs[i]);
        //     mpp.put(sorted[i], list);
        // }
        // List<List<String>> res = new ArrayList<>(mpp.values());

        // return res;

        HashMap<String, List<String>> mpp = new HashMap<>();

        for(String s: strs){
            int[] hash = new int[26];

            for(int i=0;i<s.length();i++){
                hash[s.charAt(i) - 'a']++;
            }

            String key = Arrays.toString(hash);
            mpp.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        List<List<String>> res = new ArrayList<>(mpp.values());

        return res;
        
    }
}
