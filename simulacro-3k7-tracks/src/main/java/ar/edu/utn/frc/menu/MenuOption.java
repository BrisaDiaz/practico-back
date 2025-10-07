package ar.edu.utn.frc.menu;

public record MenuOption(
    int code,
    String label,
    FuncAction action
) {

}
