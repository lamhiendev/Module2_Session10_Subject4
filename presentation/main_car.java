package presentation;

import model.Car;

public class main_car {
    static void main() {
        Car car = new Car();
        car.accelerate();
        car.printStatus();
        System.out.println();
        car.accelerate(20);
        car.printStatus();
        System.out.println();
        car.accelerate(10,2);
        car.printStatus();
    }
}
