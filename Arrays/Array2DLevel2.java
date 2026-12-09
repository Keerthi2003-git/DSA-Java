import java.util.Arrays;

public class Array2DLevel2 
 
{   //Sum of elements of matrix
    public static int sumOfElements(int[][] a)
    {
        int sum = 0;
        for(int i =0 ; i< a.length ; i++)
        {
            for(int j = 0; j <a[i].length ; j++)
            {
                sum += a[i][j]; 
            }

        }
        return sum;
    }
    public static int getMaxOfAllElements(int[][] a)
    {
        int max = a[0][0];
        for(int i = 0; i< a.length ; i++)
        {
            for(int j = 0; j<a[i].length ; j++)
            {
                if(max <a[i][j])
                {
                    max = a[i][j];
                }
            }
        }
        return max;
    }
    static int getMinElement(int[][] a)
    {
        int min = a[0][0];//Integer.Max_value
        for(int i =0 ; i<a.length ; i++)
        {
            for(int j =0 ; j<a[i].length ; j++)
            {
                if(min > a[i][j])
                {
                    min = a[i][j];
                }
            }
        }
        return min;
    }

    public static int[] getEvenOddCount(int[][] a)
    {
        int evenCount = 0;
        int oddCount = 0;
        for(int i = 0 ; i< a.length ; i++)
        {
            for(int j = 0 ; j<a[i].length ; j++)
            {
                if(a[i][j] % 2 == 0)
                {
                    evenCount++;
                }
                else
                {
                    oddCount++;
                }
            }
        }
        return new int[]{evenCount,oddCount};
    }
    public static boolean isKeyPresent(int[][] a,int key)
    {
        boolean flag = false;
        for(int  i =0 ; i<a.length ; i++)
        {
            for(int j =0 ; j<a[i].length ; j++)
            {
                if(a[i][j] == key)
                {
                   
                    flag = true;
                }

            }
        }
        return flag;
    }
    public static int sumOfMainDiagonal(int[][] a)
    {
        int sum = 0;
      
       for(int i = 0 ;i< a.length ; i++)
       {
           
             sum += a[i][i];
           
        }
       
       return sum;
    }
    public static int sumOfSecondaryDiagonal(int[][] a)
    {
        int sum = 0; 
        int j = a[0].length-1;//last column
        for(int i = 0 ; i<a.length ; i++)
        {
            sum +=a[i][j];
            j--;
            
        }
        return sum;
    }
   public static int[] getRowSum(int[][] a)
   {
      int[] arr = new int[a.length];
      for(int i = 0 ;i < a.length ;i++)
    {
        int sum = 0;
        for(int j = 0 ; j < a[i].length ; j++)
        {
            sum += a[i][j];
        }
        arr[i] = sum;
    }
    return arr;
    
   }
   public static int[] getColSum(int[][] a)
   {
     int[] arr = new int[a[0].length];
     for(int j = 0 ; j<a[0].length ; j++)
     {
         int sum =0 ;
     for(int i = 0 ; i < a.length ; i++)
     {
        sum += a[i][j];

     }
     arr[j] = sum;
    }
    return arr;
   }
    public static void main(String[] args)
    {
        int[][] a = {{3,5,9},{7,6,2},{4,8,1}};
      //  System.out.println("Sum of elments of matrix");
      //  System.out.println(sumOfElements(a));
      //  System.out.println();

      //  System.out.println("Max element of matrix");
      //  System.out.println(getMaxOfAllElements(a));
      //  System.out.println();

      //  System.out.println("Min element of matrix");
      //  System.out.println(Array2DLevel2.getMinElement(a));

      //  System.out.println("even and odd count");
      //  int [] result = getEvenOddCount(a);
     //   System.out.println(Arrays.toString(result));
      //  System.out.println("evenCount = " + result[0]);
      //  System.out.println("oddCount = " + result[1]);
      //  System.out.println();

       // System.out.println("check given key is present or not");
      //  System.out.println((isKeyPresent(a, 11)));
       // System.out.println();

      //  System.out.println("sum of main diagonal elements");
       // System.out.println(sumOfMainDiagonal(a));
       // System.out.println();

      //  System.out.println("sum of secondary diagonal elements");
      //  System.out.println(sumOfSecondaryDiagonal(a));
       // System.out.println();
        
        System.out.println("sum of rows");
        int[] result1 = getRowSum(a);
        System.out.println(Arrays.toString(result1));


        System.out.println("sum of columns");
        int[] result2 = getColSum(a);
        System.out.println(Arrays.toString(result2));


    }
}
    

