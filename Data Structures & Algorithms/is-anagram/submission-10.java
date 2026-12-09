class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;

        int[] storage = new int[26];
        for(char c : s.toCharArray()){
            storage[c - 'a']++;
        }

        for(char c : t.toCharArray()){
            if(storage[c - 'a'] > 0) storage[c - 'a']--;
            else return false;
        }

        // for(int i : storage){
        //     if(i > 0) return false;
        // }
        return true;
    }
}
