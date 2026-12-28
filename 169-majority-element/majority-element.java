class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> m = new HashMap<>();
        for(int i=0;i<nums.length;i++){
         m.put(nums[i],m.getOrDefault(nums[i],0)+1);
        }
        int max=Integer.MIN_VALUE;
        int res=0;
        for(int key : m.keySet()){
            int value = m.get(key);
            if(value>max){
                max=value;
                res=key;
            }
        }
        return res;
    }
}