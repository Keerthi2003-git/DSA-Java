import java.util.Arrays;

public class ArrayProblem11
{
    //Given daily step counts, return how many days crossed 10,000 steps and the best day's steps,
//as [days, best].
//Input to the function:  [8000, 12000, 10500, 9000, 15000]
//Return from the function:  [3, 15000]

      static int[] footSteps(int[] a)
      {
          if(a == null  || a.length == 0 )
        {    
            System.out.println("Array is empty or null");
            return new int[] {0,0};
        }
        int count = 0;
        int best = a[0];
        for(int i =0 ; i< a.length ; i++)
        {
             if(best < a[i])
            {
                best = a[i];
            }
            if(a[i] > 10000)
            {
                count++;
            }
           

        }
        return new int[]{count, best};
      }
      public static void main(String[] args)
      {
        int [] a = {10000,6000,78000,65000,32000};
        System.out.println(Arrays.toString(footSteps(a)));
          
      }
      
    
}
