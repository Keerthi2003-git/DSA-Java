public class ArrayProblem13
{
    //Return true if the numbers are in increasing order, otherwise false.
    //Input to the function:  [2, 5, 9, 14]
    //Return from the function:  true
    static boolean isIncreasingOrder(int[] a)
    {
        if(a == null || a.length == 0 )
        {    
            System.out.println("Array is empty or null");
            return false;
        }
        boolean flag = true; 
        for(int i =1 ; i<a.length ; i++)
        {
            if(a[i] < a[i-1])
            {
                flag = false;
            }
                
        }
        return flag;
    }
    public static void main(String[] args)
    {
        //int[] a = {10,20,30,50,60};
        //int[] a = {10,20,15,20};
        //int[] a = {-1,0,1,2,3};
        int[] a ={};
 
        System.out.println(isIncreasingOrder(a));
        
    }
    
}
