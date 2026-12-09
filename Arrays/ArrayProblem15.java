public class ArrayProblem15
{   //Given prices of items in a shopping cart, give a 10% discount 
    // if the total is above 1000. Return
    //the amount to pay.
    //Input to the function:  [400, 350, 450]
    //Return from the function:  1080
    static double makeDiscount(int[] a)
    {
        if(a == null || a.length == 0)
        {
            System.out.println("Array is null or empty");
            return 0;

        }
        double total_amount = 0 ;
        double discount = 0;
        
        for(int i =0 ; i<a.length ; i++)
        {
            total_amount += a[i];
        }
        if(total_amount > 1000)
        {
             discount =  total_amount*10 / 100;
        }
        double paying_Amount = total_amount - discount;
        
         return paying_Amount;
    }
    public static void main(String[] args)
    {
        int [] a = {400,350,450};
        System.out.println(makeDiscount(a));
        
    }
    
}
