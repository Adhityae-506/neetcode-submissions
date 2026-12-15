class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();

        String[] sorted = new String[strs.length];
        int ctr = 0;
        for (String s : strs) {
            char[] curr = s.toCharArray();
            Arrays.sort(curr);
            sorted[ctr++] = new String(curr);
        }
        // act opst opst act opst aht
        boolean[] visited = new boolean[sorted.length];
        for (int i = 0; i < sorted.length; i++) {
            if (visited[i]) {
                continue;
            }
            List<String> l = new ArrayList<>();
            String cur = sorted[i];
            l.add(strs[i]);
            visited[i] = true;
            for (int j = i + 1; j < sorted.length; j++) {
                if (!visited[j] && sorted[j].equals(cur)) {
                    l.add(strs[j]);
                    visited[j] = true;
                }
            }
            res.add(l);
        }
        return res;
    }
}
