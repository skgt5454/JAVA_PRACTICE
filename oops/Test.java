public class Test{
    public static void main(String[] args)
    {
        Car car = new Car();
        car.colour = "blue";
        car.speed = 40;
        car.brand = "hnm";

        car.accelerate(10);

        System.out.println(car.speed);
    }
}