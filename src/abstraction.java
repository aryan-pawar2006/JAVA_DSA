
public class Shape{

    void area() {}

}
//for the tringale
public class Triangle extends Shape{
     int base;
     int height;

     Triangle(int base,int height)
     {
         this.base=base;
         this.height=height;
     }

    @Override
    void area() {
        double Area=0.5*base*height;
        System.out.println("area of triangle is: "+Area);
    }
}
//for the square:
public class Square extends Shape{
    int side;


    Square(int side)
    {
        this.side=side;
    }

    @Override
    void area() {
        double Area=side*side;
        System.out.println("area of square is: "+Area);
    }
}



void main(String[] args) {
//Shape shape1=new Shape("triangle");
//shape1.area();

    Triangle angle1=new Triangle(2,5);
    angle1.area();

    Square square1=new Square(4);
    square1.area();
}