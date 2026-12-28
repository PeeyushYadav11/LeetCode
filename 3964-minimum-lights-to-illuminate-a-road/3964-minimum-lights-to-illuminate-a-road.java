class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int ans = 0;
        int coverage = 0;

        for (int i = 0; i < n; i++) {

            coverage = coverage+ diff[i];

            if (coverage == 0) {
                ans++;
                int position = Math.min(i + 1, n - 1);
                int left = Math.max(0, position - 1);
                int right = Math.min(n - 1, position + 1);

                diff[left]++;
                diff[right + 1]--;

                coverage++;
            }
        }
        return ans;
    }
}
