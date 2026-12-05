class Solution {
    public int[] buildArray(int[] nums) {

     int ans[]=new int[nums.length];

     build(nums, ans, 0);
        return ans;

    }
      public void build(int[] nums, int[] ans, int i)
      {
        
        if(i==nums.length)
        return;

       ans[i]=nums[nums[i]];
        build(nums, ans, i+1);
    }
}