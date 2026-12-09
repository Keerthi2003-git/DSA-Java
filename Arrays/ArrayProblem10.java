public class ArrayProblem10
{//Return the number that is closest to the average of the array.
//Input to the function:  [2, 9, 4, 15]
//Return from the function:  9
    static int getCloseToAvg(int[] a)
    {
         
        if (a == null || a.length == 0)
       {
            return -1;
        }

        int sum = 0;
        int count = 0;
        
        for (int i = 0; i < a.length; i++)
       {

            count++;
            sum += a[i]; 
            
        }
        double average = (double)sum/count;
        int closest = a[0];//closest stores the number that is nearest to the average.
        double minDiff = Math.abs(a[0] - average);
//minDiff stores the smallest distance between an element and the average.
        for (int i = 1; i < a.length; i++) {
            double diff = Math.abs(a[i] - average);

            if (diff < minDiff) {
                minDiff = diff;
                closest = a[i];
            }
        }

        return closest;

    }
    public static void main(String[] args)
    {
        int[] a = {2, 9, 4, 15};
        System.out.println(getCloseToAvg(a));
        
    }
    
}
