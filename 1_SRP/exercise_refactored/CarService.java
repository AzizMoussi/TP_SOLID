package exercise_refactored;

import java.util.List;

public class CarService {
    private final CarRepository _repository;

    public CarService(CarRepository repository) {
        _repository = repository;
    }

    public Car getBestCar() {
        List<Car> allCars = _repository.findAll();
        Car bestCar = null;

        for (Car car : allCars) {
            if (bestCar == null || car.getModel().compareTo(bestCar.getModel()) > 0) {
                bestCar = car;
            }
        }
        return bestCar;
    }

    public Car getCarById(String carId) {
        return _repository.findById(carId);
    }

    public List<Car> getAllCars() {
        return _repository.findAll();
    }
}
