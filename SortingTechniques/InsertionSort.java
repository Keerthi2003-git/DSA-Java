public class InsertionSort
{
    static void sort(int[] a){
        for(int i = 1; i<a.length ; i++)
        {
            int key = a[i];
            int j;
            for( j =i-1 ; j>=0 ; j--)
            {
                if(a[j]>key)
                {
                    a[j+1] = a[j];
                }
                else
                {
                    break;
                }
                
            }
             a[j+1] = key;
           
        }
        for (Object ele : a) 
        {
            System.out.print(ele + " ");
            
        }
        System.out.println();
    }
    public static void main(String[] args)
    {


        int[] a = {90,50,40,30,20,10};
        sort(a);

        
    }
    
}
