class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] lit = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                lit[Math.max(0, i - v)]++;
                lit[Math.min(n, i + v + 1)]--;
            }
        }
        Arrays.parallelPrefix(lit, Integer::sum);  
        int ans = 0;
        for (int i = 0; i < n;)
            if (lit[i] > 0) {
                i++;
            } else {  
                ans++;
                i += 3;
            }
        return ans;
    }
}