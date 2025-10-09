package ar.edu.utn.frc.backend.services;

import java.util.List;

import ar.edu.utn.frc.backend.entities.Driver;
import ar.edu.utn.frc.backend.repositories.Repository;

public class DriverService {
        private final Repository<Driver, Integer> repository;

        public DriverService(Repository<Driver, Integer>  repository) {
                this.repository = repository;
        }
        public void save(Driver driver) {
                repository.save(driver);
        }

        public List<Driver> getByYear(int year) {
                return repository.getByYear(year);
        }

}