public class ArrayProblem14
{  //Return the sum of the first and the last number.
   //Input to the function:  [7, 3, 9, 4]
 //Return from the function:  11

   static int sumOfFirstLAst(int[] a)
   {
      if(a == null || a.length == 0 )
      {
        System.out.println("Array is empty or null");
        return 0;
      }
      if(a.length == 1)
    {
        return a[0];
    }
      int sum = 0;
      for(int i =0 ;i< a.length ; i++)
      {
        if(i==0 || i==a.length- 1)
        {
            sum += a[i];
        }
      }
      return sum;
      //retrun a[0] + a[a.length -1];

   }
   public static void main(String[] args)
  {
    int [] a = {10,20,30,10};
    System.out.println(sumOfFirstLAst(a));

   }

    
}
