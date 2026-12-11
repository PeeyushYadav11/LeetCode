
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        int[] prefix = new int[n + 1];
        int[] suffix = new int[n + 1];

        int j = 0;

        // Calculate prefix List
        for (int i = 0; i < n; i++) {

            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j < m) {
                j++;
                prefix[i + 1] = j;
            } else {
                prefix[i + 1] = m + 1;
            }
        }

        // Calculate suffixList
        j = m - 1;
        suffix[n] = m;

        for (int i = n - 1; i >= 0; i--) {

            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j >= 0) {
                suffix[i] = j;
                j--;
            } else {
                suffix[i] = -1;
            }
        }

        // Checking replacement position
        for (int i = 0; i < n; i++) {

            if (prefix[i] < suffix[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
