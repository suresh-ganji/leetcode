class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> s1 = new HashMap<>();
        HashMap<Character,Integer> t1 = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char  ch = s.charAt(i);
            s1.put(ch,s1.getOrDefault(ch,0)+1);
        }
         for(int i=0;i<t.length();i++){
            char  ch = t.charAt(i);
            t1.put(ch,t1.getOrDefault(ch,0)+1);
        }
          if(t1.equals(s1)){
            return true;
          }
          else{
            return false;
          }
   
    }
}