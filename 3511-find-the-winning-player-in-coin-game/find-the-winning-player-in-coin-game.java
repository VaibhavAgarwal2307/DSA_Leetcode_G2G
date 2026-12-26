class Solution {
    public String winningPlayer(int x, int y) {

        boolean a=true;
        boolean b=true;
        
        while(x>0 && y>=4)
        {
            if(a)
            {
                a=false;
                b=true;
            }
            else {
                b=false;
                a=true;
            }
            x--;
            y-=4;
        }

        if(a)
        return "Bob";

        return "Alice";
    }
}