public class ArrayProblem18 
{//Return how many times the sign changes from positive to negative or negative to positive.
//Input to the function:  [3, -2, -5, 4, 6, -1]
//Return from the function:  3
   
    public static int countOfSignChange(int [] a)
{
    if(a == null || a.length == 0)
    {
        System.out.println("array is null or empty");
        return 0;
    }
    int count = 0;
    for(int i = 0 ; i< a.length-1; i++)
    {
        if(a[i]>=0 &&a[i+1]<0 || a[i]<0 && a[i+1]>=0)
        {
            count++;
        }
       
    }
    return count;
    }
    public static void main(String[] args)
    {
        int[] a = {3, -2, -5, 4, 6, -1};
         System.out.println(countOfSignChange(a));

        
    }
    
}
