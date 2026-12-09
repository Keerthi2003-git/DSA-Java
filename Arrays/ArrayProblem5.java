public class ArrayProblem5
{
    static int sumOfEvenIndexEle(int [] a)
    {  
         if(a == null  || a.length == 0 )
        {    
            System.out.println("Array is empty or null");
            return 0;
        }
    
        int sum = 0;
        for (int i = 0; i < a.length; i++)
        {
            if(i%2 == 0)
                sum += a[i];
            
        }
        return sum;
    }
    public static void main(String[] args)
    {
        int [] a = {10,30,0,5,2};
        System.out.println(sumOfEvenIndexEle(a));
        
    }
    
}
