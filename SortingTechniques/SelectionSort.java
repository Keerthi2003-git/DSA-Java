import java.util.Arrays;

public class SelectionSort
{
    static void sort(int[] a)
    {
        //int curr_min = a[0];
        for(int i =0; i< a.length -1; i++)
        {
            int minIndex = i;
            for(int j = i+1 ; j<a.length ; j++)
            {
                if(a[j] < a[minIndex])
                {
                    minIndex = j;
                }
            }
            //swap 
            int temp = a[i];
            a[i] = a[minIndex];
            a[minIndex] = temp;

            
        System.out.print("pass"+ (i+1)+ " :");
        System.out.println(Arrays.toString(a));
        
        }
        //display array for every pass
        
        for(int i =0 ; i< a.length ; i++)
        {
            System.out.print(a[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args)
    {
        int[] a = {9,0,4,2,1,3};
        SelectionSort.sort(a);
        
    }
    
}
