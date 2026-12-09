public class ArrayProblem24
{
    public static int getHighestSum(int[] a , int[] b , int[] c)
    {
        int total1 = 0 ;
        int total2 = 0 ;
        int total3 = 0 ;
        for(int i = 0 ; i < a.length ; i++)
        {
            total1 += a[i];
            total2 += b[i];
            total3 += c[i];

        }
        if(total1 > total2 && total1>total2 )
        {
            return 1;
        }
        else if(total2> total1 && total2>total3)
        {
            return 2;
        }
        else 
        {
            return 3;
        }

    }
    public static void main(String[] args) 
    {   
      int[] a =  {30, 45, 20};
      int[] b = {50, 10, 40};
      int[] c = {25, 35, 30};

      System.out.println("Highest total got by player - " +getHighestSum(a, b, c));
        
    }
    
}
