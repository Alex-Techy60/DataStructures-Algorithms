class Solution {
    public String kthDistinct(String[] arr, int k) {
        Set<String> set = new LinkedHashSet<>();
        Set<String> duplicate = new HashSet<>();
        for(String s: arr) {
            if(duplicate.contains(s)) continue;
            if(set.contains(s)) {
                duplicate.add(s);
                set.remove(s);
            } else {
                set.add(s);
            }
        }
        String result = "";
        for(String s: set) {
            result = s;
            k--;
            if(k == 0) return result;
        }
        return "";
    }
}