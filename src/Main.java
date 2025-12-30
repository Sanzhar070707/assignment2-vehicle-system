public class Main {
    public static void main(String[] args) {
        Driver d1 = new Driver("Elnur", "LIC123");
        Driver d2 = new Driver("Sanzhar", "LIC456");

        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle moto = new Motorcycle("Honda", 2018, false);
        Truck truck = new Truck("Volvo", 2015, 10.5, 4);

        car.setDriver(d1);
        moto.setDriver(d2);
        truck.setDriver(d1);

        Vehicle[] vehicles = {car, moto, truck};

        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            if (v.driver != null) {
                v.driver.displayDriverInfo();
            }
            System.out.println("-----");
        }
    }
}