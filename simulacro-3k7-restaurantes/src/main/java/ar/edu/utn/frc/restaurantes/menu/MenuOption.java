package ar.edu.utn.frc.restaurantes.menu;

public record MenuOption(
    int code,
    String label,
    FuncAction action
) {

}
