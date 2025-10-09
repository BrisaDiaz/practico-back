package ar.edu.utn.frc.restaurantes.services;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import ar.edu.utn.frc.restaurantes.entities.Cliente;
import ar.edu.utn.frc.restaurantes.entities.PlatoConsumido;
import ar.edu.utn.frc.restaurantes.repositories.RepositoryInterface;

public class ClienteService {
    private final RepositoryInterface<Cliente> repository;

    public ClienteService(RepositoryInterface<Cliente> repository) {
        this.repository = repository;
    }

    public void save(Cliente cliente) {
        repository.save(cliente);
    }

    public List<Cliente> findAll() {
        return repository.findAll();
    }

    public Map<Cliente, BigDecimal> obtenerGastoTotaleDeClientes() {
        return findAll()
                .stream()
                .collect(
                        Collectors.toMap(
                        c -> c,
                        c -> c.getPlatoConsumido().getGastoTotal()
                    )
                );
    }

    public List<Map<String, Object>> obtenerConsumosDeClientes() {
        return findAll()
                .stream()
                .map(c -> {
                    Map<String, Object> partial = new HashMap<>();
                    partial.put("cliente", c);
                    partial.put("sucursal", c.getSucursal().getNombre());
                    PlatoConsumido plato = c.getPlatoConsumido();

                    partial.put("platoConsumido", plato);
                    return partial;
                }).toList();
    }
}
