
public class Main {
    public static void main(String[] args) {




        Circle circle=new Circle();
//        radius беребиз
        circle.setRadius(7);
//        radius алабыз
        double r=circle.getRadius();
//        static методду чакырабы
        System.out.println("Radius  "+(r));
        System.out.println("Area:  "+Circle.area(r));
        System.out.println("Circumference:  "+Circle.circumference(r));










    }
}