public class ArrayProblem23 
{
    public static int getSavings(int[] a,int[] b)
    {
        int savings  = 0;
        
        for(int i = 0 ; i < a.length ; i++)
        {
            if(a[i] > b[i])
            {
                int diff = a[i]-b[i];
                savings += diff;
            
            }
        }
        return savings;
    }
    public static void main(String[] args)
    {
        int[] shop1  = {100, 250, 80, 40};
        int[] shop2 =  {90, 260, 70, 45};
        System.out.println("Total saving is :"+ getSavings(shop1, shop2));
        
    }

    
}
