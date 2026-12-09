import java.util.Arrays;

public class ArrayProblem12
{//Return the array with every negative number replaced by 0.
//Input to the function:  [5, -3, 8, -1, 0]
//Return from the function:  [5, 0, 8, 0, 0]
    static int[] makeNegativeZero(int[] a)
    {
        if(a == null  || a.length == 0 )
        {    
            System.out.println("Array is empty or null");
            return new int[] {0,0};
        }
        int[] result = new int[a.length];
        for(int i = 0 ;i < a.length ; i++)
        {
            if(a[i] < 0)
            {
                result[i] = 0; 
            }
            else
            {
                result[i] = a[i];
            }
        }
        return result;
    }
    public static void main(String[] args)
    {
        int[] a = {-1,20,-40,50,-60};
        int[] res = makeNegativeZero(a);
        System.out.println(Arrays.toString(res));
        
    }
        
    
}
