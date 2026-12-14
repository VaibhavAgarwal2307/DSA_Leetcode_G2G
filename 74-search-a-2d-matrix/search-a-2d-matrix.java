class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        int row=matrix.length;
        int col=matrix[0].length;

        int beg=0;
        int end=row*col-1;

        while(beg<=end)
        {
           int mid=beg+(end-beg)/2;

           int midVal=matrix[mid/col][mid%col];
            if(midVal==target)
            return true;

            if(midVal>target)
            {
                end=mid-1;
            }
            else beg=mid+1;
        }

        return false;
    }
}