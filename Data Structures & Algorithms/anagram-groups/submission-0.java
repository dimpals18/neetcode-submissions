class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> res=new HashMap<>();
        for(String s: strs){
            char[] newarr=s.toCharArray();
            Arrays.sort(newarr);
            String sorted=new String(newarr);
            res.putIfAbsent(sorted,new ArrayList<>());
            res.get(sorted).add(s);
        }
        return new ArrayList<>(res.values());
    }
}
