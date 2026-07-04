class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
        return false;
        }
        HashMap<Character, Integer> map = new HashMap<>();
        char t1 = 'a';
        
        for (int i = 0; i < s.length(); i++){
            t1 = s.charAt(i);
            if (map.containsKey(t1)){
                map.put(t1,map.get(t1) + 1);
            }
            else{
                map.put(t1,1);
            }
        }

        for (int i = 0; i < t.length(); i++){
            t1 = t.charAt(i);
            if (!map.containsKey(t1)) {
            return false;
            }
            map.put(t1,map.get(t1) - 1);
            if (map.get(t1) < 0)
                return false;
        }

        return true;
    }
}
