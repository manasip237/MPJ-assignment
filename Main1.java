class Shapes {

    
    void area(int side) {
        System.out.println("Area of Square = " + (side * side));
    }

   
    void area(int length, int breadth) {
        System.out.println("Area of Rectangle = " + (length * breadth));
    }

  
    void area(double radius) {
        System.out.println("Area of Circle = " + (3.14 * radius * radius));
    }
}

public class Main1 {
    public static void main(String[] args) {
        Shapes s = new Shapes();

        s.area(5);          
        s.area(4, 6);       
        s.area(3.5);        
    }
}