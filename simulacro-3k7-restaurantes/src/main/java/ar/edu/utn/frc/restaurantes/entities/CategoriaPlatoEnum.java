package ar.edu.utn.frc.restaurantes.entities;

public enum CategoriaPlatoEnum {
    ENTRADA,
    PRINCIPAL,
    POSTRE,
    BEBIDA;

    public static CategoriaPlatoEnum fromString(String categoria){
        return switch(categoria.toLowerCase()){
            case "entrada" -> ENTRADA;
            case "principal" -> PRINCIPAL;
            case "postre" -> POSTRE;
            case "bebida" -> BEBIDA;
            default -> throw new IllegalArgumentException("Categoría de plato desconocida: " + categoria);
        };
    }
}
