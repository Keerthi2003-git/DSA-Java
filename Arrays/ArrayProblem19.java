public class ArrayProblem19
{//Given runs scored in each over of a cricket match, return the over number (starting from 1) with
//the most runs.
//Input to the function:  [6, 12, 4, 15, 9]
//Return from the function:  4
  
  public static int getOversOfMostRuns(int[] a)
  {
    if(a == null || a.length == 0)
    {
        System.out.println("array is null or empty");
        return 0;
    }
    int largest = a[0];
    int index=1;
    for(int i =0 ;i< a.length ; i++)
    {
       
        if(a[i]>largest)
        {
           
            largest =a[i];
           
            index=i+1;
        }
        
      
        

    }
    return index;
   

  }
  public static void main(String[] args)
  {
    int[] a = {6, 12, 4, 15, 9};
    System.out.println(getOversOfMostRuns(a));

      
  }
    
}
