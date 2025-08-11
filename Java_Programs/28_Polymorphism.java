interface Shape { double area(); }
class Rect implements Shape { double w,h; Rect(double w,double h){this.w=w;this.h=h;} public double area(){return w*h;} }
class Square implements Shape { double s; Square(double s){this.s=s;} public double area(){return s*s;} }
public class Polymorphism {
    public static void main(String[] args){
        Shape r = new Rect(2,3), s = new Square(4);
        System.out.println(r.area() + ", " + s.area());
    }
}
