public class ArrayProblem9 
{//Return how many numbers are divisible by both 3 and 5.
//Input to the function:  [15, 9, 30, 10, 45, 7]
//Return from the function:  3
    static int  divisibleBy3And5(int[] a)
    {
          if(a == null  || a.length == 0 )
        {    
            System.out.println("Array is empty or null");
            return 0;
        }
        int count = 0;
        for(int i =0 ;i<a.length ;i++)
        {
            if(a[i]%3 == 0 && a[i]%5 == 0)
            {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args)
    {
        int [] a = {15, 9, 30, 10, 45, 7};
        System.out.println(divisibleBy3And5(a));
        
    }
    
}
