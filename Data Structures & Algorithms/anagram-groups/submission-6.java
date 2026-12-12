class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String s : strs){
            char[] count = new char[26];
            for(char c : s.toCharArray()){
                count[c - 'a']++;
            }

            StringBuilder sb = new StringBuilder();
            for(int i = 0 ; i < count.length; i++){
                sb.append(count[i]).append("#");
            }

            if(map.containsKey(sb.toString())){
                map.get(sb.toString()).add(s);
            }else{
                map.put(sb.toString(), new ArrayList(List.of(s)));
            }
        }

        return new ArrayList<>(map.values());
    }
}
