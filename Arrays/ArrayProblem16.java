public class ArrayProblem16 
{//Return how many numbers are palindromes (read the same both ways, like 121).
  //Input to the function:  [121, 45, 7, 1331, 80]
  //Return from the function:  3
    static int palindromeCount(int [] a)
    {
        int count = 0;
        for(int i =0 ; i<a.length ; i++)
        {
             if (palindrome(a[i])) {
            count++;
             
        }
    }
        return count;
    
}
    static boolean palindrome(int a)
    {
        int temp = a;
        int rev = 0;
        while(temp != 0)
        {
            int digit = temp % 10;
            rev = rev*10+digit;
            temp /= 10;
            
        }
        return rev == a;
    }
    public static void main(String[] args) 
    {
        int[] a = {121, 45, 7, 1331, 80};
        System.out.println(palindromeCount(a));
        
    }
    
    
}
