public class ArrayProblem21 
{//Given two arrays of the same length, return a new array with the bigger number at each position.
//Input to the function:  [4, 9, 2, 7] and [6, 3, 8, 7]
//Return from the function:  [6, 9, 8, 7]
    public static int[] biggerNum(int[] a,int[] b)
    {
        int[] num = new int[a.length];
        for(int i =0 ; i<a.length ; i++)
        {
            if(a[i]>b[i])
            {
                num[i]= a[i];
            }
            else
            {
                num[i] = b[i];
            }
        }
        return num;
    }
    public static void main(String[] args)
    {
        int[] a = {4, 9, 2, 7};
        int[] b ={6, 3, 8, 7};
        int[] result = biggerNum(a, b);
        for(int i =0 ; i<result.length ; i++)
        {
            System.out.print(result[i]+" ");
        }

        
    }
    
}
