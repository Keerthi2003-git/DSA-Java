public class ArrayProblem20
{//Given Ravi's and Sita's marks in the same five subjects, return in how many subjects Ravi scored
//more than Sita.
//Input to the function:  [78, 65, 90, 55, 82] and [70, 80, 85, 60, 82]
//Return from the function:  2
    public static int CountOfMaxMarks(int[] a,int[] b)
    {
        if((a == null || b == null) || (a.length == 0||b.length==0))
        {
            System.out.println("array is null or empty");
            return 0;
        }
        int count = 0;
        for(int i =0 ;i< a.length;i++)
        {
           
                if(a[i] > b[i])
                {
                    count++;
                }
            

        }
        return count;

    }
    public static void main(String[] args) 
    {
        int[] a ={78, 65, 90, 55, 82};
        int[] b = {70, 80, 85, 60, 82};
        System.out.println(CountOfMaxMarks(a, b));

        
    }
    
}
