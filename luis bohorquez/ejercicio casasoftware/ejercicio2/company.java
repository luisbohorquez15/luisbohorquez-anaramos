

public class company
{
   public void createsoftware(){
       employee[] employees ={
           new designer(),
           new programmer(),
           new tester(),
        
       };
       for (employee e : employees){
           e.dowork();
       }
   }
}