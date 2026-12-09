public class ArrayTraverseTechniques
{
    void printReverseArray(int[] nums)//right to left
    {
        for(int i = nums.length-1 ; i>=0 ; i--)//single pointer
        {
            System.out.print(nums[i]+ " ");
        }
        
    }
    //Print index : 0 value:10 
    //      index : 1 value :20 ......
    void printIndexValue(int[] nums)//left to right
    {
        for(int i =0 ; i<nums.length ; i++)//single pointer
        {
            System.out.println("Index :" + i +" "  +"value :" + nums[i]);
        }
    }

    //print first half of the array
    void printHalfArray(int[] nums)
    {
        //for(int i = 0 ; i<=a.length-1/2 ; i++)  can also use
        for(int i =0 ; i<nums.length/2 ; i++)
        {
            System.out.print(nums[i]+ " ");
        } 
    }
    //print alternate elements of array
    void  printAlternateStart(int[] nums)
    {
        for(int i = 1 ; i< nums.length ; i+=2)
        {
            System.out.print(nums[i] + " ");

        }
    }
    
    //print alternate elements from end
     void  printAlternateEnd(int[] nums)
    {
        for(int i = nums.length-1 ; i>= 0 ; i-=2)
        {
            System.out.print(nums[i] + " ");

        }
    }

    //print even index elements of an array
    void printEvenIndexElements(int[] nums)
    {
        for(int i = 0 ; i< nums.length ; i++)
        {
            if(i % 2 == 0)
                System.out.print(nums[i] +" ");

        }
    }

      //print even index elements of an array
    void printOddIndexElements(int[] nums)
    {
        for(int i = 0 ; i< nums.length ; i++)
        {
            if(i % 2 != 0)
                System.out.print(nums[i] +" ");

        }
    }

    //print greater than given number
      void printGreaterThanGiven(int[] num , int target )
      {
        for(int  i =0 ;i < num.length ; i++)
       {
          if(num[i] > target)
          {
            System.out.print(num[i]+ " ");
          }

       }
      }

      //print between given elements
      void printBetweenOfGiven(int[] nums ,int a ,int b)
      {
        for (int i = 0; i < nums.length; i++)
        {
            if(nums[i] >a && nums[i]<b)
                System.out.print(nums[i] + " ");
        }
    
      }
      
      //print divisible by given number
      void printDivByGiven(int[] num , int target )
      {
        for(int  i =0 ;i < num.length ; i++)
       {
          if(num[i] % target == 0)   // if(num[i] / target == 0) 
          {
            System.out.print(num[i]+ " ");
          }

       }
      }

    

    public static void main(String[] args)
    {
        ArrayTraverseTechniques obj = new ArrayTraverseTechniques();

        int[] nums = {10,20,30,40};

        //obj.printReverseArray(nums);

        //obj.printIndexValue(nums);

        //obj.printHalfArray(nums);

        //obj.printAlternateStart(nums);

        //obj.printAlternateEnd(nums);

        //obj.printEvenIndexElements(nums);

       // obj.printOddIndexElements(nums);

       // obj.printGreaterThanGiven(nums, 20);

       // obj.printBetweenOfGiven(nums, 10, 40);

       obj.printDivByGiven(nums, 20);
        
    }
}