class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> sMap = new HashMap<>();
        Map<Character, Integer> tMap = new HashMap<>();
        char[] sArr = s.toCharArray();
        char[] tArr = t.toCharArray();
        if(s.length() != t.length()){
            return false;
        }
        else {
            for(char ch: sArr){
                sMap.put(ch, sMap.getOrDefault(ch,0)+1);
        }
            for(char ch: tArr){
                tMap.put(ch, tMap.getOrDefault(ch,0)+1);
        }
            return sMap.equals(tMap);
        }
    }
}
