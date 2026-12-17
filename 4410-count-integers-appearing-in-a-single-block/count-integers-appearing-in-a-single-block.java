class Solution {
    public int countSpecialIntegers(int[] nums) {

   if(nums.length==1)
   return 1;

        List<Integer> list= new ArrayList<>();
        Set<Integer> set=new HashSet<>();

        for(int i=0; i<nums.length; i++)
        {  
            if(list.contains(nums[i]) && nums[i]!=nums[i-1])
            set.add(nums[i]);

            else if(list.contains(nums[i]))
            continue;

            else list.add(nums[i]);
        }
        return list.size()-set.size();
    }
}