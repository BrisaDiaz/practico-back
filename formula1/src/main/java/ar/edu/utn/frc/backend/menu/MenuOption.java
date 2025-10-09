package ar.edu.utn.frc.backend.menu;

public record MenuOption(
    int code,
    String label,
    FuncAction action
) {

}
