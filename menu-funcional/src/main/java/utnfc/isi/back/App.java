package utnfc.isi.back;

import java.util.List;

import utnfc.isi.back.menu.MenuOption;
import utnfc.isi.back.app.Actions;
import utnfc.isi.back.app.DataSeeder;
import utnfc.isi.back.menu.ApplicationContext;
import utnfc.isi.back.menu.Menu;

public class App {
    public static void main(String[] args) {
        var ctx = ApplicationContext.getInstance();
        ctx.put("personas", DataSeeder.generar(200));

        var actions = new Actions();
        var opciones = List.of(
            new MenuOption(1, "Listar (20 primeras)", actions::listar),
            new MenuOption(2, "Buscar por texto",    actions::buscar),
            new MenuOption(3, "Top N por edad",      actions::topEdades),
            new MenuOption(4, "Conteo por ciudad",   actions::conteoPorCiudad),
            new MenuOption(5, "Estadísticas de edad",actions::estadisticasEdad)
        );
        new Menu("Menú Funcional — Etapa 3", opciones).run(ctx);
    }
}