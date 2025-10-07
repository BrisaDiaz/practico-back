package ar.edu.utnfrc.backend.menu;

public record MenuOption(
    int code,
    String label,
    FuncAction action
) {

}
