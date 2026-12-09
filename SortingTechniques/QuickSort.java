public class QuickSort 
{
    public static int sort(int[] a,int low,int high)
    {
        int pivot = a[low];
        int i = low+1;
        int j = high;
        while(i <= j)
        {
             while(i<=high && a[i]<=pivot)
            {
                i++;
                

            }
            while(j>=low &&a[j]>pivot)
            {
                j--;
              
            }
            if(i<j)
            {
                //swap elements
            int temp = a[i];
            a[i] = a[j];
            a[j] = temp;
            }
           
        }
        //swap pivot
        int temp = pivot;
        a[low] = a[j];
        a[j] = temp;

         return j;
    }
      public static void partition(int[] a ,int low,int high)
    {  //divides the array until we get single element
        if(low >= high)//base condition [recursion stops]
        {
            return;
        }
        
        int pivot = sort(a, low, high);
        partition(a, low, pivot-1);
        partition(a, pivot+1, high);
        
    }
    public static void main(String[] args)
    {
       
       // int[] a = {50,40,20,30,60};
        int[] a = {10,45,50,30,40,40,60};
        int low = 0;
        int high = a.length-1;
        partition(a, low, high);
        for(int i = 0 ; i< a.length; i++)
        {
            System.out.print(a[i]+ " ");
        }
        

        
    }
    
}
