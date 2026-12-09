public class ArrayOperations
{
    //blueprint
    int[] array;
    int length;
    int rightIndex;//size of array

    public ArrayOperations()
    {     //constructor
        //decoration
         length = 5;
         array = new int[length];
       
        rightIndex = 0;
    }
     
    //insert  at end
    void insertAtEnd(int value)
    {
        //edge case ,array is full
        if(rightIndex == length)
        {
            System.out.println("Array is full");
            return;
        }
        else
        {
            array[rightIndex] = value;
            rightIndex++;
        }
    }
    //insert at start
    void insertAtFirst(int value)
    {
        if(rightIndex == length)
        {
            System.out.println("Array is full");
            return;
        }
        else
        {
            //shift elements
            for(int i = rightIndex - 1 ; i>= 0 ; i--)
            {
                array[i+1] = array[i];
            }
            
            //insert value
            array[0] = value;
            rightIndex++;//increase size as we inserted one element extra
        }
    }

    //insert at any position
    void insertAtanyPos(int position ,int value)
    {
      
        if(rightIndex == length)
        {
            System.out.println("Array is full");
            return;
        }
        if(position < 0 || position > rightIndex)
        {
            System.out.println("Invalid position number");
            return;

        }
        //shift
        for(int i = rightIndex -1 ; i>=position ; i -- )
        {
           array[i+1] = array[i];
        }
        array[position] = value;
        rightIndex++; //increment size for extra value adding

      



    }
    void deleteAtFirst()
    {
        if(rightIndex == 0)
        {
            System.out.println("array is empty ,can't delete");
            return;
        }
        for(int i =0; i<rightIndex-1;i++)
        {
            array[i]=array[i+1];
        }
        rightIndex--;
        array[rightIndex]=0;
 
    }

    void deleteAtEnd()
    {
        if (rightIndex == 0)
        {
            System.out.println("array is empty,no elements to delete");
        }
        else
        {
           rightIndex--;
           array[rightIndex] = 0;//optional
           
        }
    }
  
   void deleteAtAnyPosition(int position)
   {
      if(rightIndex == 0)
    {
        System.out.println("array is empty,can't delete");
    }
     if(position > rightIndex || position < 0)
    {
        System.out.println("Inavlid position");
    }
    else
    {
        for (int i = position; i < rightIndex - 1; i++)
    {
        array[i] = array[i + 1];
    }

    // Reduce the logical size
    rightIndex--;
    array[rightIndex] = 0;
}
    
   }
public void printElements()
{
    System.out.println("Index\tValue");

    for (int i = 0; i < length; i++)
    {
        if (i < rightIndex)
            System.out.println(i + "\t" + array[i]);
        else
            System.out.println(i + "\t");
    }

    System.out.println("Size: " + rightIndex);
}


   
    
}
