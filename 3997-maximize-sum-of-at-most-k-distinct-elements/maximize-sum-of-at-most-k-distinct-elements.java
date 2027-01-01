class Solution {
    public int[] maxKDistinct(int[] nums, int k) {
        
        List<Integer> list=new ArrayList<>();

        Arrays.sort(nums);

        int c=0;

        for(int n=nums.length-1; n>=0; n--){

            if(list.contains(nums[n]))
            continue;

            c++;
            list.add(nums[n]);

            if(c==k)
            break;
        }

int i=0;
        int ans[]=new int[list.size()];

        for(int n: list)
        {
            ans[i]=n;
            i++;
        }
        return ans;
    }
}