package ar.edu.utn.frc.restaurantes.menu;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import ar.edu.utn.frc.restaurantes.context.ApplicationContext;
import ar.edu.utn.frc.restaurantes.entities.Cliente;
import ar.edu.utn.frc.restaurantes.entities.PlatoConsumido;
import ar.edu.utn.frc.restaurantes.services.ClienteService;

public class Actions {
    private static final String CLIENTE_SERVICE_KEY = "clienteService";

    public ClienteService getClientService(ApplicationContext ctx) {
        return ctx.get(CLIENTE_SERVICE_KEY, ClienteService.class)
                .orElseThrow(() -> new IllegalStateException(CLIENTE_SERVICE_KEY + " no disponible."));
    }

    public void listarConsumosDeClientes(ApplicationContext ctx) {
        ClienteService clienteService = getClientService(ctx);

        List<Map<String, Object>> resultado = clienteService.obtenerConsumosDeClientes();
        for (Map<String, Object> map : resultado) {
            Cliente cliente = (Cliente) map.get("cliente");
            String sucursal = (String) map.get("sucursal");
            PlatoConsumido platoConsumido = (PlatoConsumido) map.get("platoConsumido");
            System.out.println("INFORMACIÓN DEL CLIENTE:");
            System.out.println(cliente);
            System.out.println("SUCURSAL: " + sucursal);
            System.out.println("PLATO CONSUMIDO:");
            System.out.println(platoConsumido);
            System.out.println("--------------------------------------------------");
        }

    }

    public void mostrarGastoTotalDeClientes(ApplicationContext ctx) {
        ClienteService clienteService = getClientService(ctx);

        Map<Cliente, BigDecimal> resultado = clienteService.obtenerGastoTotaleDeClientes();
        for (Map.Entry<Cliente, BigDecimal> entry : resultado.entrySet()) {
            Cliente cliente = (Cliente) entry.getKey();
            BigDecimal gastoTotal = (BigDecimal) entry.getValue();
            System.out.println("INFORMACIÓN DEL CLIENTE:");
            System.out.println(cliente);
            System.out.println("GASTO TOTAL: $" + gastoTotal);
            System.out.println("--------------------------------------------------");
        }
    }
}
