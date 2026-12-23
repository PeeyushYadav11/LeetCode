class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] prev = new int[26];
        Arrays.fill(prev, -1);

        long sum=0;

        for(int i=0;i<n; i++){
            int ch = s.charAt(i)-'a';
            int start = i-prev[ch];
            int end = n-i;

            sum = sum + (long)start*end;
            prev[ch]=i;
        }

        return sum;

    }
}