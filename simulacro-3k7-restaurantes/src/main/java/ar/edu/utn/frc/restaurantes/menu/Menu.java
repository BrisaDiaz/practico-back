package ar.edu.utn.frc.restaurantes.menu;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

import ar.edu.utn.frc.restaurantes.context.ApplicationContext;

public class Menu {
    private final Map<Integer, MenuOption> optionsMap;
    private final List<MenuOption> sortedOptions;
    private final String menuTitle;
    private static final int EXIT_CODE = 0;
    private static final String SCANNER_KEY = "in";

    public Menu(String menuTitle, List<MenuOption> menuOptions) {
        this.menuTitle = menuTitle;
        
        this.sortedOptions = menuOptions.stream()
            .sorted(Comparator.comparingInt(MenuOption::code))
            .collect(Collectors.toList());

        this.optionsMap = menuOptions.stream()
            .collect(Collectors.toMap(MenuOption::code, option -> option));

        if (!optionsMap.containsKey(EXIT_CODE)) {
            MenuOption exitOption = new MenuOption(EXIT_CODE, "Salir", c -> System.out.println("Saliendo del sistema..."));
            this.optionsMap.put(EXIT_CODE, exitOption);
            this.sortedOptions.add(exitOption);
            this.sortedOptions.sort(Comparator.comparingInt(MenuOption::code));
        }
    }

    /**
     * Inicia el bucle principal, inyectando el Scanner y gestionando su ciclo de vida.
     */
    public void run(ApplicationContext ctx) {
        // Inyectar el Scanner en el contexto con la clave "in" al inicio
        Scanner scanner = new Scanner(System.in);
        ctx.put(SCANNER_KEY, scanner);
        
        int optionCode;
        
        do {
            showOptions();
            optionCode = readOption(ctx);
            
            MenuOption selectedOption = optionsMap.get(optionCode);

            if (selectedOption != null) {
                if (optionCode != EXIT_CODE) {
                    System.out.println("--- Ejecutando opción " + selectedOption.code() + ": " + selectedOption.label() + " ---");
                }
                // Invocación a action.run(ctx)
                selectedOption.action().run(ctx);
            } else {
                System.out.println("❌ Opción inválida. Por favor, ingrese un código numérico válido.");
            }
            
        } while (optionCode != EXIT_CODE);

        // Cierre y remoción del Scanner al final
        scanner.close();
        ctx.remove(SCANNER_KEY);
    }

    private void showOptions() {
        System.out.println("\n=== " + this.menuTitle + " ===");
        for (MenuOption option : sortedOptions) {
            System.out.printf("%d. %s\n", option.code(), option.label());
        }
        System.out.print("Seleccione una opción: ");
    }

    private int readOption(ApplicationContext ctx) {
        // Recuperar el Scanner del contexto para la lectura
        Scanner scanner = ctx.get(SCANNER_KEY, Scanner.class)
                             .orElseThrow(() -> new IllegalStateException("Scanner 'in' no disponible."));

        int option = -1;
        if (scanner.hasNextInt()) {
            option = scanner.nextInt();
        } else {
            scanner.nextLine();
            return -1; 
        }
        scanner.nextLine(); // Consumir el salto de línea
        return option;
    }
}