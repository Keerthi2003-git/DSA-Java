public class Array2DLevel3
{
    public static void revRows(int[][] a)
    {
        for(int i =0 ;i< a.length ; i++)
        {
           int left = 0;
           int right = a[i].length-1;

           while(left<right)
          {
             int temp = a[i][left];
             a[i][left] = a[i][right];
             a[i][right] = temp;

             left++;
             right--;
          }
        }
    }
    public static void printBoundaryEle(int[][] a)
    {
        for(int i = 0 ; i<a.length ; i++)
        {
            for(int j = 0 ; j<a[i].length ; j++)
            {
                if((i >0 && i<a.length-1) && (j>0 && j<a[i].length-1))
                {
                    continue;
                }
                System.out.print(a[i][j]+ " ");
            }
            System.out.println();
        }
    }
    public static void printCornerElemnts(int[][] a)
    {
        for(int i =0 ; i< a.length ; i++)
        {
            for(int j =0 ;j<a[i].length ; j++)
            {
                if((i==0 ||i==a.length-1) && (j==0  || j==a.length-1))
                {
                    System.out.print(a[i][j]+" ");
                }
            }
        }
    }
    public static int[][] transposeMatrix(int[] [] a)
    {
        int[] [] result = new int[a.length][a[0].length];
        for(int i =0 ;i<a.length ;i++)
        {
            for(int j =0 ;j <a[i].length ; j++)
            {
                result[j][i] = a[i][j];
            }
        }
        return result;
    }
    public  void inPlaceTranspose(int[][] a)
    {
        if( a == null || a.length == 0 )
        {
            System.out.println(" array is null");
            return ;
        }
        for(int i = 0 ; i< a.length ;i++)
        {  
            //check it is square matrix or not
           if(a.length != a[0].length)
          {
            return;
          }
        int j = i+1;
        while(j < a[i].length)
        {
            int temp = a[j][i];
            a[j][i] = a[i][j];
            a[i][j] = temp;
            j++;
        } 
    }
    for(int i =0; i<a.length ; i++)
       {
        for(int j =0 ;j<a[i].length ;j++)
        {
            System.out.print(a[i][j]+ " ");
        }
        System.out.println();
       }
    }
    public static int[][] getSumOfTwoMatrices(int[][] a, int[][] b)
    {
        if(a == null || b ==null)
        {
            return new int[0][0];
        }
        int [][] c = new int[a.length][a[0].length];
        for(int i = 0 ; i < a.length ; i++)
        {
             //edge case
            if(a.length != b.length || a[i].length != b[i].length)
            {
            return new int[0][0];
            }
            for(int j = 0 ; j < a[0].length ; j++)
            {
                c[i][j] = a[i][j] + b[i][j];


            }
        }
        return c;
    }
    public static void printArray(int[][] a)
    {
       for(int i =0; i<a.length ; i++)
       {
        for(int j =0 ;j<a[i].length ;j++)
        {
            System.out.print(a[i][j]+ " ");
        }
        System.out.println();
       }
    }
    
   

    
    public static void main(String[] args)
    {
        int[][] a = {{3,5,9},{7,6,2},{4,8,1}};
        //revRows(a);
        //printArray(a);
        //printBoundaryEle(a);
        //printBoundaryEle(a);
        // printCornerElemnts(a);
        //int [][] transpose = transposeMatrix(a);
       // for(int i = 0; i<transpose.length ;i++)
       // {
        //     for(int j =0 ;j<transpose[i].length ; j++)
        //    {
        //        System.out.print(transpose[i][j]+" ");
        //    }
        //    System.out.println();
       // }
      // Array2DLevel3 obj = new Array2DLevel3();
      // obj.inPlaceTranspose(a);
      // printArray(a);
      int[][] b = {{1,1,1},{1,0,1},{1,1,1}};
      int [] [] add = getSumOfTwoMatrices(a, b);
      for(int i =0 ; i < add.length ; i++)
      {
        for(int j = 0 ; j < add[i].length ; j++)
        {
            System.out.print(add[i][j]+" ");
        }
        System.out.println();
      }
       
        
    }
    
}
