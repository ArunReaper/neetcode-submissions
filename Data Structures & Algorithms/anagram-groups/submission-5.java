class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String s : strs){
            char[] c = s.toCharArray();
            Arrays.sort(c);
            String x = new String(c);
            if(map.containsKey(x)){
                map.get(x).add(s);
            }else{
                map.put(x, new ArrayList<>(List.of(s)));
            }
        }

        List<List<String>> result = new ArrayList<>();
        for(List<String> arr : map.values()){
            result.add(arr);
        }
        return result;
    }
}
