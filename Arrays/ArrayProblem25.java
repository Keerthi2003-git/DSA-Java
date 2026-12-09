public class ArrayProblem25 
{
    public static int[] averageOfArray(int[] a ,int[] b,int [] c)
    {
        
        int count1 = 0 ;
        int sum1 = 0 ;
        for(int i = 0 ; i < a.length; i++ )
        {
            count1++;
            sum1 += a[i];
        }
        int  avg1 = sum1 / count1;

        int count2 = 0;
        int sum2 = 0;
        for(int i = 0 ; i < b.length ; i++)
        {
            count2++;
            sum2+=b[i];
            
        }
        int avg2 = sum2 / count2;

        int count3 = 0;
        int sum3 = 0;
        for(int i = 0 ; i < c.length ; i++)
        {
            count3++;
            sum3 += c[i];
            
        }
        int avg3 = sum3 / count3;



        return new int[]{avg1,avg2,avg3};
    }
    public static void main(String[] args)
    {
        int[] a = {10,20,30};
        int[] b = {5,15};
        int[] c = {8,8,8,8};
        int [] res = averageOfArray(a, b, c);
        for(int i = 0 ;i < res.length ; i++)
        {
            System.out.print(res[i]+ " ");
        }
        System.out.println();
    }
    
}
