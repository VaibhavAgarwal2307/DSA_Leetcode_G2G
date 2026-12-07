class Solution {
    public int minimumBuckets(String hamsters) {

        char[] arr=hamsters.toCharArray();

        int c=0;
        
        for(int i=0; i<arr.length; i++)
        {
         if(arr[i]=='H')
         {
            if(i>0 && arr[i-1]=='B')
            continue;

            if(i<arr.length-1 && arr[i+1]=='.')
            {
                arr[i+1]='B';
                c++;
            }

            else if(i>0 && arr[i-1]=='.')
         {
           arr[i-1]='B';
           c++;
         }
         else return -1;

         }

    }
    return c;
    }
}