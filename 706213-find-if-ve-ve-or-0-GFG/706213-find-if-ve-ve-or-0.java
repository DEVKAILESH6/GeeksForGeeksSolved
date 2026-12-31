import java.util.Scanner;
class GFG 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // code here
        if(n == 0)
        {
            System.out.println("Zero");
        }
        else if(n > 0)
        {
             System.out.println("Positive");
        }
        else
        {
            System.out.println("Negative");
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna