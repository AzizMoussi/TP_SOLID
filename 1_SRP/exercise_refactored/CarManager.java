package exercise_refactored;

import java.util.List;

public class CarManager {
    private final CarService _carService;

    public CarManager(CarService carService) {
        _carService = carService;
    }

    public Car getFromDb(String carId) {
        return _carService.getCarById(carId);
    }

    public Car getBestCar() {
        return _carService.getBestCar();
    }

    public List<Car> getAllCars() {
        return _carService.getAllCars();
    }
}
