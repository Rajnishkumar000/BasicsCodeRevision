class Car {
    String make;
    String model;
    int year;
    Car(String make, String model, int year){
        this.make = make; this.model = model; this.year = year;
    }
    void display(){ System.out.println(year + " " + make + " " + model); }
}
public class CarClass {
    public static void main(String[] args) {
        Car c = new Car("Honda","City",2020);
        c.display();
    }
}
