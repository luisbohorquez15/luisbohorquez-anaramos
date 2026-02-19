

public class outsourcingcompany extends company{
    @Override 
    public employee[] getemployees(){
        return new employee[] {
            new tester(),
            new programmer(),
        };
    }
}