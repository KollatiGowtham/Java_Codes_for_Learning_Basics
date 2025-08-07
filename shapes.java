interface Shape{
    double area();
    double perimeter();
}
class rectangle implements Shape{
    double width, height;
    rectangle(double width, double height){
        this.width = width;
        this.height = height;
    }
    public double area(){
        return width * height;
    }
    public double perimeter(){
        return 2*(width+height);
    }
    }
class circle implements Shape{
    double radius;
    circle(double radius){
        this.radius=radius;
    }
    public double area(){
        return Math.PI*radius*radius;
    }
    public double perimeter(){
        return 2*Math.PI*radius;
    }
}
class shapes{
    public static void main(String[] args){
        rectangle rect=new rectangle(4,5);
        System.out.println("Rectangle Area"+rect.area());
        System.out.println("Rectangle Perimeter"+rect.perimeter());
        circle cir=new circle(4);
        System.out.println("Circle Area:"+cir.area());
        System.out.println("Circle Perimeter"+cir.perimeter());
    }
}
