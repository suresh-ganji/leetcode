class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> m = new HashMap<>();
         for(int i=0;i<strs.length;i++){
            char[] arr = strs[i].toCharArray();
            Arrays.sort(arr);
            String key = String.valueOf(arr);
            if(m.containsKey(key)){
                m.get(key).add(strs[i]);
            }
            else{
                ArrayList<String> group =new ArrayList<>();
                group.add(strs[i]);
                m.put(key,group);
            }
         }
         return new ArrayList<>(m.values());

    }
}