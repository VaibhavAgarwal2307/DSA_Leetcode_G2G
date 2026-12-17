class Solution {
    public boolean checkPrimeFrequency(int[] nums) {

        Map<Integer, Integer> map=new HashMap<>();
        
        for(int i=0; i<nums.length; i++)
        {
        map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }

        for(int n: map.values())
        {  int c=0;
            if(n<2)
            continue;
            for(int i=2; i*i<=n; i++)
            {
                if(n%i==0)
                {
                    c++;
                    break;
                }
            }
            if(c==0)
            return true;
        }

        return false;
    }
}