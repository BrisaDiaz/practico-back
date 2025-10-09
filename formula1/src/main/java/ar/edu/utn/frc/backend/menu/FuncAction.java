package ar.edu.utn.frc.backend.menu;

import ar.edu.utn.frc.backend.context.ApplicationContext;

@FunctionalInterface
public interface FuncAction {
    void run(ApplicationContext ctx);
}
