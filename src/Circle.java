public class Circle {
//   константа
    private static final double PI=3.14;
//    private поле
    private double radius;
//    setter
    public void setRadius(double radius){
        this.radius=radius;
    }
//    getter
    public double getRadius(){
        return radius;
    }
//    static метод-аянт
    public static double area(double radius){
        return PI*radius*radius;
    }
//    static метод-тегеректин узундугу
    public static double circumference(double radius){
        return PI*2*radius;
    }



}
