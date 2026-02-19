

public class GameDevCompany extends company 
{
    @Override
    public employee[] getemployees(){
        return new employee[] {
            new designer(),
            new programmer(),
            
        };
    }
}