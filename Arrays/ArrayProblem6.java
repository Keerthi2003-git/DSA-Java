public class ArrayProblem6 
{ //Given a week of temperatures, return how many days were hotter than the day before.
//Input to the function:  [30, 32, 31, 35, 36, 34, 37]
//Return from the function:  4


    static int temperature(int[] a)
    { 
          if(a == null  || a.length == 0 )
        {    
            System.out.println("Array is empty or null");
            return 0;
        }
        int count = 0;
        for (int i = 1; i < a.length; i++)
        {
            if(a[i] > a[i-1])
            {
                count++;
            }
            
        }
        return count;
    }
    public static void main(String[] args)
    {
        //int [] a = {12, 9, 45,77,34,111};
        //int[] a = {10};
        //int[] a = {10,-20,0,5,7,-9,0};
        //int[] a = {-5,-6,-4,-3,-1,-6,-7};
       // int[] a = {0,0,0,0};
        int[]  a = {-30};
        System.out.println(temperature(a));
        
    }
    
}
