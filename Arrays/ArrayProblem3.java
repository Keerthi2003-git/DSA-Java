import java.util.Arrays;
public class ArrayProblem3
{//Return all numbers that are greater than 50 and less than 100.
//Input to the function:  [45, 67, 100, 52, 99, 120, 50]
//Return from the function:  [67, 52, 99]

static int[] num(int [] a)
{   if(a == null  || a.length == 0 )
        {    
            System.out.println("Array is empty or null");
            return new int[0] ;
        }
    int count = 0;
    for (int i = 0; i < a.length; i++)
    {
        if(a[i] >50 && a[i]<100)
        {
            count++;
        }
     }
     int [] result = new int[count];
     int index = 0 ;
     for(int i =0 ;i < a.length;i++)
     {
        if (a[i] > 50 && a[i]<100)
            result[index++] = a[i];
     }
     return result;
}
   public static void main(String[] args)
   {
      int[] a = {10,56,89,90,20,40};
     // int[] res = num(a);
      System.out.print(Arrays.toString(num(a)));

       
   }
    
}
