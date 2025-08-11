interface Drivable { void drive(); }
class Car implements Drivable { public void drive(){ System.out.println("Driving"); } }
public class InterfaceExample {
    public static void main(String[] args){
        Drivable d = new Car(); d.drive();
    }
}
