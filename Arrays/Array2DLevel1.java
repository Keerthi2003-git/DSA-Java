public class Array2DLevel1
{
    public static void printMatrix(int[] [] a)
   {
       for(int i = 0; i<a.length ; i++)
      {
        for(int j = 0 ; j <a[i].length ; j++)//a[0].length
        {
            System.out.print(a[i][j]+" ");
        }
        System.out.println();

      }

   }

   public static void printAdress(int[][] a)
   {
        System.out.println(a);
   }

   public static void printRowAdress(int[][] a)
   {
    for(int  i =0 ; i< a.length ; i++)
    {
        System.out.println("row "+ i +" address " + a[i] +" ");
    }
   }

   public static void printRowCount(int[][] a)
   {
        System.out.println(a.length);
   }

    public static void printColumnCount(int[][] a)
   {
        System.out.println(a[0].length);
   }

   public static void printFirstRow(int[][]a)
   {
        
         for(int j =0; j<a[0].length ; j++)
        {
            System.out.print(a[0][j]+" ");
        }
   }

   public static void printFirstColumn(int[][]a)
   {
         for(int i = 0 ; i <a.length ; i++)
        {
            System.out.print(a[i][0]+" ");
        }
        System.out.println();
   }

   public static void printLastRow(int[][] a)
   {
      for(int j=0; j<a[0].length ;j++)
    {
        System.out.print(a[a.length-1][j]+" ");
    }
   }

   public static void printLastColumn(int[][] a)
   {
    for(int i = 0 ; i < a.length ; i++)
    {
        System.out.print(a[i][a.length-1]+ " ");//0,2 1,2 2,2
    }
   }

   public static void printMainDiagnal(int[][] a)
   {
      for(int i = 0 ; i < a.length ; i++)
      {
        for(int j = 0 ; j <a[0].length ; j++)
        {
            if(i == j)
            {
            System.out.print(a[i][j]+" ");
            }
        }
        
      }
   }

      public static void printSecondaryDiagnal(int[][] a)
      {
        int j = a[0].length-1;
        for(int i = 0 ; i< a.length ; i++)
        {
            
                 System.out.print(a[i][j]+ " ");
                 j--;
        }
      }
   
    public static void main(String[] args)
    {
        System.out.println("Printing matrix");
        int arr [][] = {{3,5,9},{7,6,2},{4,8,1}};

        System.out.println("printing matrix");
        printMatrix(arr);

        System.out.println("print address of matrix");
        printAdress(arr);
        
        System.out.println("print address of row");
        printRowAdress(arr);

        System.out.println("print row count");
        printRowCount(arr);


        System.out.println("print col count");
        printRowCount(arr);

        System.out.println("print first row");
        printFirstRow(arr);
        System.out.println();

        System.out.println("print first column");
        printFirstColumn(arr);
        System.out.println();

        System.out.println("print last row");
        printLastRow(arr);
        System.out.println();

        System.out.println("print last column");
        printLastColumn(arr);
        System.out.println();

        System.out.println("print main diagnal");
        printMainDiagnal(arr);
        System.out.println();

        System.out.println("print secondary diagnal");
        printSecondaryDiagnal(arr);
                
    }

}