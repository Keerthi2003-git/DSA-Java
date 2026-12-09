public class BubbleSort
{
     static void sort(int[] a)//
    {//edge case
        for(int i =0 ; i < a.length ; i++)
        {
            for(int j= 0 ;j < a.length-1-i ; j++)
            {
                if(a[j] > a[j+1])
                {
                    int temp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = temp;
                }
            }
        }
        for(int i =0 ; i<a.length ; i++)
        {
            System.out.print(a[i]+ " ");
        }
        System.out.println();
    }
    public static void main(String[] args)
    {
        int[] a ={4,3,2,1,0};
        BubbleSort.sort(a);
        
    }
    
}
