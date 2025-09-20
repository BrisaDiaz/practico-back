package ar.edu.utn.frc.bda.k7;

public class ParserPeticionesCSV implements ParserPeticiones {

    @Override
    public Peticion parsear(String linea) {
        String[] campos = linea.split(",");

        return new Peticion(
            campos[0],
            campos[1],
            Long.parseLong(campos[2]),
            Integer.parseInt(campos[3])
        );
    }

}
