package exercise_refactored;

import java.util.List;

public class CarRepository {
    private List<Car> _carsDb;

    public CarRepository(List<Car> cars) {
        _carsDb = cars;
    }

    public Car findById(String carId) {
        for (Car car : _carsDb) {
            if (car.getId().equals(carId)) {
                return car;
            }
        }
        return null;
    }

    public List<Car> findAll() {
        return _carsDb;
    }
}
