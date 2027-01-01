class Solution 
{
    public ArrayList<Integer> printNumbers(int n) 
    {
        // code here
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i = 1; i <= n; i++)
        {
            if(i % 7 == 0)
            {
                break;
            }
            if(i % 3 == 0)
            {
                continue;
            }
            arr.add(i);
        }
        return arr;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna