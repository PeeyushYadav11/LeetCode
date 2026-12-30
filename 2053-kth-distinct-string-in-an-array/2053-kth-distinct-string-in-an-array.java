class Solution {
    public String kthDistinct(String[] arr, int k) {

        Map<String, Integer> stock = new HashMap<>();

        for(String val:arr){
            if(stock.containsKey(val)){
                stock.merge(val,1,Integer::sum);
            }
            else{
                stock.put(val,1);
            }
        }
        for(String val:arr){
            if(stock.get(val)==1){
                k--;
                if(k==0){
                    return val;
                }
            }
        }
        return "";

        
    }
}