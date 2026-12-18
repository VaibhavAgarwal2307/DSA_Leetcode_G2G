class Solution {
    public int largestInteger(int n, int s) {

        if(s==0)
        return 0;

        if(s>45)
        return -1;
        
        if(n==1)
        {
            if(s>9)
            return -1;

            return s;
        }
      

        String str="";
      
      if(n==2)
      {
        if(s>18)
        return -1;

        else if(s<=9)
        {
      str=str+s+"0";
      return Integer.parseInt(str);
        }

        else
        {
            str=str+"9"+(s-9);
            return Integer.parseInt(str);
        }
      }

if(n==3)
{
    if(s>27)
    return -1;

    else if(s<=9)
    {
        str=str+s+"0"+"0";
        return Integer.parseInt(str);
    }
    else if(s>9 && s<=18)
    {
        str=str+"9"+ (s-9)+"0";
        return Integer.parseInt(str);
    }
 else if(s>18 && s<=27)
    {
        str=str+"9"+ "9"+(s-18);
        return Integer.parseInt(str);
    }
}

if(n==4)
{
    if(s>36)
    return -1;

    else if(s<=9)
    {
        str=str+s+"0"+"0"+"0";
        return Integer.parseInt(str);
    }

    else if(s>9 && s<=18)
    {
        str=str+"9"+(s-9)+"0"+"0";
        return Integer.parseInt(str);
    }

    else if(s>18 && s<=27)
    {
        str=str+"9"+ "9"+(s-18)+"0";
        return Integer.parseInt(str);
    }

    else
    {
        str=str+"9"+ "9"+ "9" + (s-27);
        return Integer.parseInt(str);
    }
}

if(n==5)
{
    if(s>45)
    return -1;

    else if(s<=9)
    {
        str=str+s+"0"+"0"+"0"+"0";
        return Integer.parseInt(str);
    }

    else if(s>9 && s<=18)
    {
        str=str+"9"+(s-9)+"0"+"0"+"0";
        return Integer.parseInt(str);
    }

    else if(s>18 && s<=27)
    {
        str=str+"9"+ "9"+(s-18)+"0"+"0";
        return Integer.parseInt(str);
    }

   else if(s>27 && s<=36)
    {
        str=str+"9"+ "9" + "9" +(s-27)+"0";
        return Integer.parseInt(str);
    }
    else
    {
        str=str+"9"+ "9"+ "9"+"9"+(s-36);
        return Integer.parseInt(str);
    }
}

        return -1;
    }
}