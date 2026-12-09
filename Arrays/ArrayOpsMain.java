public class ArrayOpsMain
{
     public static void main(String[] args)
    {
        //memory created,mane construct madidvi
        ArrayOperations myarray = new ArrayOperations();
        System.out.println("Intialize array");
        myarray.printElements();
        myarray.insertAtEnd(20);
        myarray.insertAtEnd(30);
        System.out.println("after inserting 20 and 30 at end");
        myarray.printElements();
        myarray.insertAtFirst(30);
        System.out.println("after inserting 30 at start");
        myarray.printElements();
        myarray.insertAtanyPos(2, 100);
        System.out.println("after inserting 100 at any posiions");
        myarray.printElements();

        //invalid positions
      //  myarray.insertAtanyPos(-1, 99);
      //  myarray.insertAtanyPos(7, 100);
      //  myarray.printElements();


        //array if full
       // myarray.insertAtFirst(35);
        //myarray.insertAtEnd(99);
       // myarray.insertAtanyPos(2, 56);


         myarray.deleteAtFirst();
         System.out.println("after deleting 100 at first");
         myarray.printElements();

        myarray.deleteAtEnd();
        System.out.println("after deleting last");
        myarray.printElements();

        myarray.deleteAtFirst();
        System.out.println("after deleting first");
        myarray.printElements();

        myarray.deleteAtAnyPosition(2);
        System.out.println("after deleting at 2nd position");
        myarray.printElements();


        
    }
    
    
}
