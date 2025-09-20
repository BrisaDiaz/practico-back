package ar.edu.utn.frc.bda.k7;

@FunctionalInterface
public interface ParserPeticiones {
 
    Peticion parsear(String linea);
    
}
