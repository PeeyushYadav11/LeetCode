class Solution {
    public int secondHighest(String s) {
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        int count =0;
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch) && count==0){
                largest = ch-'0';
                count++;
                
            }
            if(Character.isDigit(ch) && count ==1){
                int num = ch-'0';
                
                if(largest > num){
                    count++;
                    second = num;
                }
                if(largest<num) {
                    second = largest;
                    largest=num;
                    count++;
                }
            }
            if(Character.isDigit(ch) && count>1){
                int num= ch-'0';
                if(largest<num){
                    second=largest;
                    largest=num;
                }
                if(largest>num && second<num){
                    second=num;
                }

            }
            

        }
        if(count<2) return -1;
        return second;
        
    }
}