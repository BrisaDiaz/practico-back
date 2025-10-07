package ar.edu.utn.frc.restaurantes.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import ar.edu.utn.frc.restaurantes.entities.Cliente;
import ar.edu.utn.frc.restaurantes.entities.Sucursal;
import ar.edu.utn.frc.restaurantes.repositories.ClienteRepository;
import ar.edu.utn.frc.restaurantes.repositories.RepositoryInterface;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;

public class ClienteService {
    private final RepositoryInterface repository;

    public ClienteService(RepositoryInterface repository) {
        this.repository = repository;
    }

    public void save(Cliente cliente) {
        repository.save(cliente);
    }

    public List<Cliente> findAll() {
        return repository.findAll();
    }

    public List<Map<String, Object>> obtenerGastoTotaleDeClientes() {
        return findAll()
                .stream()
                .map(c -> {
                    Map<String, Object> partial = new HashMap<>();
                    partial.put("cliente", c);
                    partial.put("gastoTotal", c.getGastoTotal());
                    return partial;
                }).toList();
    }

    public List<Map<String, Object>> obtenerConsumosDeClientes() {
        return findAll()
                .stream()
                .map(c -> {
                    Map<String, Object> partial = new HashMap<>();
                    partial.put("cliente", c);
                    partial.put("sucursal", c.getSucursal().getNombre());
                    List<String> platos = c.getConsumos()
                    .stream()
                    .map(p -> p.getNombre())
                    .distinct()
                    .toList();
                    partial.put("platosConsumidos", platos);
                    return partial;
                }).toList();
    }
}
