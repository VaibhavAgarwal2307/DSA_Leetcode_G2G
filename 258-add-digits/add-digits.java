class Solution {
    public int addDigits(int num) {
        
        if(num<10)
        return num;

        return addDigits(digitSum(num));
    }

    int digitSum(int num)
    {
        int s=0;
        if(num==0)
        return 0;

        return num%10+ digitSum(num/10);
    }
}