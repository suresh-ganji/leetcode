class Solution {
    public boolean wordPattern(String pattern, String s) {
     HashMap<Character,String> map =new HashMap<>();
     HashMap<String,Character> m =new HashMap<>();
     String[] ns = s.trim().split("\\s+");
      if(pattern.length()!=ns.length){
        return false;
     }
     for(int i=0;i<pattern.length();i++){
        char a= pattern.charAt(i);
        String b = ns[i];
        if(map.containsKey(a)&& !map.get(a).equals(b)){
            return false;
        }
        if(m.containsKey(b)&& m.get(b)!=a){
            return false;
        }
        map.put(a,b);
        m.put(b,a);
     } 
     return true; 
    }
}