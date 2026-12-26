class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        List<Integer> blb=new ArrayList<>();

        boolean[] isOn=new boolean[101];

for(int b: bulbs)
{
    isOn[b]=!isOn[b];
}


for(int i=1; i<=100; i++)
{
    if(isOn[i])
    blb.add(i);
}
return blb;

    }
}