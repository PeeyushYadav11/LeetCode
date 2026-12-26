class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> bulb = new HashSet<>();
        for(int i=0;i<bulbs.size(); i++){
            if(bulb.contains(bulbs.get(i))){
                bulb.remove(bulbs.get(i));
            }
            else{
                bulb.add(bulbs.get(i));
            }
        }
        List<Integer> ans =new ArrayList<>(bulb);

        Collections.sort(ans);

        return ans;



    }
}