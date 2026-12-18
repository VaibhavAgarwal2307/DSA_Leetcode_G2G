class Solution {
    public List<Integer> findValidElements(int[] nums) {

        List<Integer> list=new ArrayList<>();

        int c=0;
        list.add(nums[0]);

        if(nums.length<2)
        return list;

        if(nums.length==2)
        {
            list.add(nums[1]);
            return list;
        }
        
        for(int i=1; i<nums.length-1; i++)
        {
            c=0;
            for(int j=0; j<nums.length; j++)
            {
                if(i==j)
                continue;
                if(nums[i]<=nums[j])
                {
                    if(j<i)
                    {
                    j=i;
                    continue;
                    }
                }
                if(nums[i]>nums[j] && j==i-1)
                break;

                else if(nums[i]<=nums[j] && j>i)
                {
                    c=1;
                    break;
                }
            }
            if(c==0)
            list.add(nums[i]);
        }
        list.add(nums[nums.length-1]);
        return list;
    }
}