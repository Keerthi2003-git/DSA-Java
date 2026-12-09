public class LinearSearch
{//boolean
    boolean isKeyPresent(int[] a,int key)
   {
      boolean flag = false;
    for(int i = 0; i<a.length ; i++)
    {
        if(key == a[i])
        {
            flag=true;
            break;
        }
     }
     return flag;
   }
    //int return index

    int giveIndexOfKey(int[] a ,int key)
    {
        for(int i =0 ; i< a.length ; i++)
        {
            if(key == a[i])
            {
                return i;

                
            }
        }
        return -1;
    }
    //print
    void search(int[] a,int key)
    {
        for(int i =0 ; i<a.length ; i++)
        {
            if(key == a[i])
            {
                System.out.println("key found");
                return;
            }
        }
        System.out.println("not found");
    }

    public static void main(String[] args)
    {
        LinearSearch obj = new LinearSearch();
        int [] a = {10,40,60,70,80};
      //  System.out.println(obj.isKeyPresent(a, 80));
        System.out.println(obj.giveIndexOfKey(a,70 ));
        obj.search(a, 80);
        
    
    }
}
