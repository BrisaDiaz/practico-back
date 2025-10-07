package ar.edu.utn.frc.restaurantes.utils;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import ar.edu.utn.frc.restaurantes.context.ApplicationContext;
import ar.edu.utn.frc.restaurantes.services.ClienteService;
import ar.edu.utn.frc.restaurantes.services.PlatoConsumidoService;
import ar.edu.utn.frc.restaurantes.services.SucursalService;
import ar.edu.utn.frc.restaurantes.entities.CategoriaPlatoEnum;
import ar.edu.utn.frc.restaurantes.entities.Cliente;
import ar.edu.utn.frc.restaurantes.entities.PlatoConsumido;
import ar.edu.utn.frc.restaurantes.entities.Sucursal;

public class CsvParser {
    private static final String CSV_SPLIT_REGEX = ",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)";
    private static final String CLIENTE_SERVICE_KEY = "clienteService";
    private static final String SUCURSAL_SERVICE_KEY = "sucursalService";
    private static final String CONSUMO_SERVICE_KEY = "consumoService";
    private static final String FILE_URL = "src/main/resources/files/consumos.csv";

    public static void parseConsumos(ApplicationContext ctx) {
        ClienteService clienteService = ctx.get(CLIENTE_SERVICE_KEY, ClienteService.class)
                .orElseThrow(() -> new IllegalStateException(CLIENTE_SERVICE_KEY+" no disponible."));
        SucursalService sucursalService = ctx.get(SUCURSAL_SERVICE_KEY, SucursalService.class)
                .orElseThrow(() -> new IllegalStateException(SUCURSAL_SERVICE_KEY+" no disponible."));
        PlatoConsumidoService consumoService = ctx.get(CONSUMO_SERVICE_KEY, PlatoConsumidoService.class)
                .orElseThrow(() -> new IllegalStateException(CONSUMO_SERVICE_KEY+" no disponible."));

        Path path = Path.of(FILE_URL);
        Map<String, Cliente> clientesMap = new HashMap<>();
        Map<String, Sucursal> sucursalesMap = new HashMap<>();

        try {
            Files.lines(path).limit(2000).skip(1).map(line -> line.split(CSV_SPLIT_REGEX)).forEach(campos -> {

                Sucursal sucursal = sucursalesMap.get(campos[9]);

                if (sucursal == null) {
                    sucursal = Sucursal.builder()
                    .id(null)
                    .nombre(campos[9])
                    .clientes(new ArrayList<>())
                    .consumos(new ArrayList<>())
                    .build();

                    sucursalService.save(sucursal);
                    sucursalesMap.put(sucursal.getNombre(), sucursal);
                }

                Cliente cliente = clientesMap.get(campos[0]);

                if (cliente == null) {
                    cliente = Cliente.builder()
                            .id(null)
                            .dni(campos[0])
                            .nombre(campos[1])
                            .email(campos[2])
                            .telefono(campos[3])
                            .direccion(campos[4])
                            .sucursal(sucursal)
                            .consumos(new ArrayList<>())
                            .build();

                    clienteService.save(cliente);
                    clientesMap.put(campos[0], cliente);
                }

                PlatoConsumido consumo = PlatoConsumido.builder()
                .id(null)
                .nombre(campos[5])
                .categoria(CategoriaPlatoEnum.fromString(campos[6]))
                .precio(Double.parseDouble(campos[7]))
                .cantidad(Integer.parseInt(campos[8]))
                .cliente(cliente)
                .sucursal(sucursal)
                .build();

                consumoService.save(consumo);

            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}