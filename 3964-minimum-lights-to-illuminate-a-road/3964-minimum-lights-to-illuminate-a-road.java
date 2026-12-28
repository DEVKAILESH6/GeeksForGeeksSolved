class Solution 
{
    public int minLights(int[] lights) 
    {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for(int i = 0; i < n; i++) 
        {
            if(lights[i] > 0) 
            {
                diff[Math.max(0, i - lights[i])]++;
                diff[Math.min(n, i + lights[i] + 1)]--;
            }
        }
        int ans = 0, cov = 0, c = -1;
        for(int i = 0; i < n; i++) 
        {
            cov += diff[i];
            if(cov <= 0 && i > c) 
            {
                ans++;
                c = i + 2;
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna