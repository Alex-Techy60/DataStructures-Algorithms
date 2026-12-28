class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] power = new int[n+1];
        for(int i=0; i<n; i++) {
            int v = lights[i];
            if(v == 0) continue;
            int start = Math.max(0, i - v);
            int end = Math.min(n - 1, i + v) + 1;
            power[start]++;
            power[end]--;
        }
        for(int i=1; i<=n; i++) {
            power[i] = power[i] + power[i-1];
        }
        int result = 0;
        int curr = 0;
        for(int i=0; i<=n; i++) {
            if(power[i] == 0 && i != n) curr++;
            else {
                int add = (curr + 2) / 3;
                result += add;
                curr = 0;
            }
        }
        return result;
    }
}