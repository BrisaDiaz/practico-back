package ar.edu.utn.frc.restaurantes.menu;

import ar.edu.utn.frc.restaurantes.context.ApplicationContext;

@FunctionalInterface
public interface FuncAction {
    void run(ApplicationContext ctx);
}
