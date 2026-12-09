public class BinarySearch
{
    static int search(int[] a,int key)
    {
        if(a == null || a.length == 0)
        {
            System.out.println("Array is empty or null");
            return -1;
        }
        int lindex = 0;
        int rindex = a.length - 1;
        while(lindex <= rindex)
        {
            int mid = lindex+(rindex-lindex)/2;
            if(a[mid] == key)
                return mid;
            else if(a[mid] < key)
                lindex =  mid+1;
            else 
                rindex = mid -1;
               

        }
        return -1;

    }
     public static void main(String[] args)
    {
        //null
        //empty
        //negative
        //single ele
        int[] a = {10,30,40,50};
        int index=BinarySearch.search(a, 40);
        if(index != -1)
            System.out.println("Element is found at" + index);
        else
            System.out.println("Element not found");
         
     }
    
}
