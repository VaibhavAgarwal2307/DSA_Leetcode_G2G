class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        List<Integer> blb=new ArrayList<>();

        for(int i: bulbs)
        {
            if(blb.contains(i))
            blb.remove(Integer.valueOf(i));
            else
            blb.add(i);
        }

        Collections.sort(blb);
        return blb;
    }
}