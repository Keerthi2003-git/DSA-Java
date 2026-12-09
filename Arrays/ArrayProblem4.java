public class ArrayProblem4
{  //Return the difference between the largest and the smallest number.
   //Input to the function:  [14, 3, 27, 9]
   //Return from the function:  24


    static int getDiffOfMaxMin(int [] nums)
    {
        
        if (nums  == null || nums.length == 0)
       {
         System.out.println("Array is null or empty");
         return -1;
       }
        int largest = nums[0];
        int smallest = nums[0];
        
        for(int i =1 ; i< nums.length ; i++)
        {
            if(nums[i] > largest)
            {
                largest = nums[i];
            }
            else if (nums[i] < smallest)
            {
                smallest = nums[i];
            }
        }
        int diffrence  = largest - smallest ;
        return diffrence;
    }
    public static void main(String[] args)
    {
        //int [] a = {10,30,40,50 ,90,101};
        //int[] a = {};
        //int[] a = null;
        //int[] a = {-10,-20,-30,-50};
        //int[] a = {10,20,-30,-60,-5};
        //int[] a = {0,0,0,0,0};
        //int[] a = {-100};
        int[] a = {20};


        System.out.println(getDiffOfMaxMin(a));
        
    }    
    
}






/*static long diffOfMaxMin(int[] a)
    {
      if (a == null || a.length == 0) {
        return -1;
    }

    int largest = a[0];
    int smallest = a[0];

    for (int i = 1; i < a.length; i++)
    {
        if (a[i] > largest)
        {
            largest = a[i];
        }
        if (a[i] < smallest)
        {
            smallest = a[i];
        }
    }

    return (long) largest - smallest;
} */