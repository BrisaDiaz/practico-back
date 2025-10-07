package ar.edu.utn.frc.menu;

import ar.edu.utn.frc.context.ApplicationContext;

@FunctionalInterface
public interface FuncAction {
    void run(ApplicationContext ctx);
}
