import java.util.Arrays;

public class ArrayProblem7
{ //Return a new array where every odd number is doubled and every even number is halved.
//Input to the function:  [4, 7, 10, 3]
//Return from the function:  [2, 14, 5, 6]

    static int[] oddDoubleEvenHalf(int[] a)
    {
          if(a == null  || a.length == 0 )
        {    
            System.out.println("Array is empty or null");
            return new int[] {0,0};
        }
        int [] b = new int[a.length];
        for(int  i =0 ;i< a.length ; i++)
        {
            if(a[i] % 2 == 0)
            {
                b[i] = a[i]/2;
            }
            else
            {
                b[i] = a[i] * 2;
            }

        }
        return b;
    }
    public static void main(String[] args)
    {
        int [] a  = {4,7,10,3};
       
        System.out.println(Arrays.toString(oddDoubleEvenHalf(a)));
        
    }
    
}
