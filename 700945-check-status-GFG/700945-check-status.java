class Solution 
{
    public boolean checkStatus(int a, int b, int flag)
    {
        // code here
        if(flag == 0 && (a >= 0 && b < 0 || a < 0 && b >= 0))
        {
            return true;
        }
        if(flag == 1 && a < 0 && b < 0)
        {
            return true;
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna