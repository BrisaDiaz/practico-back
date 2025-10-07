package ar.edu.utnfrc.backend.menu;

import ar.edu.utnfrc.backend.context.ApplicationContext;

@FunctionalInterface
public interface FuncAction {
    void run(ApplicationContext ctx);
}
