
class Solution {

    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] p = new long[n + 1];
        long[] q = new long[n + 1];

        for (int i = 0; i < n; i++) {
            p[i + 1] = p[i] + nums[i];
            q[i + 1] = q[i] + cost[i];
        }

        long INF = Long.MAX_VALUE / 4;

        long[] prev = new long[n + 1];
        long[] curr = new long[n + 1];

        java.util.Arrays.fill(prev, INF);
        prev[0] = 0;

        long ans = INF;

        for (int g = 1; g <= n; g++) {

            java.util.Arrays.fill(curr, INF);

            long[] m = new long[n + 1];
            long[] b = new long[n + 1];

            int head = 0, tail = 0;

            for (int i = 1; i <= n; i++) {

                int j = i - 1;

                if (prev[j] != INF) {

                    long slope = -q[j];
                    long intercept = prev[j];

                    while (tail - head >= 2) {

                        long left = (b[tail - 1] - b[tail - 2])
                                * (m[tail - 2] - slope);

                        long right = (intercept - b[tail - 2])
                                * (m[tail - 2] - m[tail - 1]);

                        if (left >= right) {
                            tail--;
                        } else {
                            break;
                        }
                    }

                    m[tail] = slope;
                    b[tail] = intercept;
                    tail++;
                }

                if (head < tail) {

                    long x = p[i] + (long) k * g;

                    while (tail - head >= 2) {

                        long v1 = m[head] * x + b[head];
                        long v2 = m[head + 1] * x + b[head + 1];

                        if (v2 <= v1) {
                            head++;
                        } else {
                            break;
                        }
                    }

                    curr[i] = x * q[i]
                            + m[head] * x + b[head];
                }
            }

            ans = Math.min(ans, curr[n]);

            long[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return ans;
    }
}
