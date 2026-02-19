

public abstract class company{
    public void createsoftware(){
        employee[] employees = getemployees();
        for (employee e: employees){
            e.dowork();
        }
    }
    public abstract employee[] getemployees();
}