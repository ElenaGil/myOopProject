public class Main {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle("VW", "modelX", 2022);
        Car auto = new Car("BMW", "x5", 2024, 5);

        System.out.println(vehicle);
        System.out.println(auto);
    }
}
