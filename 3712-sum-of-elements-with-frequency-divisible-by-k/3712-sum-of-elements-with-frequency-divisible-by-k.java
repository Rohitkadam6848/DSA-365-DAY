class Solution {
    public int sumDivisibleByK(int[] nums, int k) {
        int n=nums.length;
        int ans=0;

        HashMap<Integer,Integer> map=new HashMap<>();

        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }

        for(int num : map.keySet()){
            int freq= map.get(num);

            if(freq%k==0){
                ans+=freq*num;
            }
        }

        return ans;


    }
}