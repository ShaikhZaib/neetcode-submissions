class Solution 
{
    public String multiply(String num1, String num2) 
    {
        // If either number is zero,
        // the answer is zero.
        if (num1.equals("0") || num2.equals("0")) return "0";

        int m = num1.length();
        int n = num2.length();

        // Maximum digits possible:
        // len(num1) + len(num2)
        int[] result = new int[m + n];

        // Reverse strings so index 0 
        // becomes the last significant digit.
        num1 = new StringBuilder(num1).reverse().toString();
        num2 = new StringBuilder(num2).reverse().toString();

        // Multiply every pair of digits.
        for (int i = 0; i < m; i++)
        {
            for (int j = 0; j < n; j++)
            {
                int product = (num1.charAt(i) - '0') * (num2.charAt(j) - '0');

                // Add product to correct position.
                result[i + j] += product;

                // carry goes to next position.
                result[i + j + 1] += result[i + j] / 10;

                // Keep only one digit.
                result[i + j] %= 10;
            }
        }

        // Build answer from most significant digit.
        StringBuilder answer = new StringBuilder();

        int index = result.length - 1;

        // Skip leading zeros.
        while (index >= 0 && result[index] == 0)
        {
            index--;
        } 

        while (index >= 0)
        {
            answer.append(result[index--]);
        }

        return answer.toString();
    }
    // Time Complexity -> O(m * n)
    // Space Complexity -> O(m + n)
}