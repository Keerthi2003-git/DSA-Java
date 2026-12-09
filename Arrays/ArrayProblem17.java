import java.util.Arrays;

public class ArrayProblem17
{//Return a new array where each number is replaced by the sum of its digits.
//Input to the function:  [123, 45, 9]
//Return from the function:  [6, 9, 9]

    static int[] sumOfDigits(int[] a)
    {
        int [] arr = new int[a.length];
        for(int i =0 ;i<a.length ;i++)
        {
            arr[i] = digitSum(a[i]);
        }
        return arr;

    }
    static int digitSum(int a)
    {
        int temp = a;
        int sum = 0;
        while(temp != 0)
        {
            int digit = temp % 10;
            sum += digit;
            temp /= 10;
            
        }
        return sum;
    }
    public static void main(String[] args) 
    {
        int [] a= {10,20,30,40};
        System.out.println(Arrays.toString(sumOfDigits(a)));
        
    }

    
}
