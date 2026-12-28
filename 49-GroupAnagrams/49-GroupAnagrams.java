// Last updated: 28/12/2026, 11:06:02
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        // 字符串长度不等的情况
        for(String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            if(!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(s);
        }
        List<List<String>> result = new ArrayList<>();
        for(List<String> value : map.values()) {
            result.add(value);
        }
        return result;
    }
}