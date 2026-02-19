

public class trasnport
{
   private Engine engine;
   private Driver driver;
   
   public trasnport(Engine engine, Driver driver){
       this.engine = engine;
       this.driver = driver;
   }
   
   public void deliver(String destination, String cargo ){
       driver.navigate();
       engine.move();
       
       
}
}