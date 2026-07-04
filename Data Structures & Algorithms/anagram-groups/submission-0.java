class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        char[] cc;
        HashMap<String, List<String>> map = new HashMap<>();
        for (String s : strs){
            cc = s.toCharArray();
            Arrays.sort(cc);
            String key = new String(cc);

            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }

            map.get(key).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
