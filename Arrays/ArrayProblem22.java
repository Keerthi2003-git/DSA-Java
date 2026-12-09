public class ArrayProblem22 
{//Return the numbers in the first array that are not present in the second array.
//Input to the function:  [1, 4, 6, 8, 10] and [4, 8, 12]
//Return from the function:  [1, 6, 10]
    public static int[] numNotInSecond(int[] a,int[] b)
    {
        int[] temp = new int[a.length];
        int counter =0;
       
        for(int i =0; i<a.length ; i++)
        {
             boolean flag = false;
            
            for(int j=0; j<b.length ; j++)
            {
                if(a[i] == b[j])
                {
                    flag = true;
                    break;
                }
                
            }
            if (!flag)
           {
            temp[counter] = a[i];
            counter++;
           }
           
        }
        int[] arr = new int[counter];
        for(int i =0; i< counter ;i++)
        {
            arr[i] = temp[i];
        }
    
       return arr;

    }
    public static void main(String[] args)
    {
        int[] a = {1, 4, 6, 8, 10};
        int[] b = {4, 8, 12};
        int[] result = numNotInSecond(a, b);
        for (Object elem : result) 
        {
            System.out.print(elem+" ");
            
        }

        
    }
    
}
