package com.actividades.semana2.puerto;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Map;

import com.opencsv.CSVReaderHeaderAware;

public class Puerto {
    private ArrayList<Barco> barcos = new ArrayList<>();

    public void cargarDatos() {
        try (CSVReaderHeaderAware reader = new CSVReaderHeaderAware(
                new FileReader("src\\main\\data\\barcos.csv"))) {
            Map<String, String> line;
       
            while ((line = reader.readMap()) != null) {
                String idCapitan =line.get("guid");
                String nombre = line.get("name2");
                String apellido = line.get("name1");
                int antiguedad = Integer.parseInt(line.get("numberrange"));

                Capitan capitan = new Capitan(idCapitan, nombre, apellido, antiguedad);

                String matricula = line.get("alphanumeric");
                int nroMuelle = Integer.parseInt(line.get("name"));
                double capacidad = Double.parseDouble(line.get("normaldist"));
                double costoAlquilerXHora = Double.parseDouble(line.get("currency"));

                barcos.add(new Barco(matricula, nroMuelle, capacidad, costoAlquilerXHora, capitan));
            }
        } catch (Exception e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
    
    public double calcularRecaudacionTotal() {
        double recaudacionTotal = 0.0;
        for (Barco barco : this.barcos) {
            recaudacionTotal += barco.calcularCostoTotal(15);
        }
        return recaudacionTotal;
    }

    public void listarBarcosConCaptianMas18AniosExperiencia() {
        System.out.println("*********BARCOS CUYOS CAPITANES tienen +18 AÑOS DE EXPERIENCIA*********");
        boolean existenBarcos = false;
        for (Barco barco : this.barcos) {
            if (barco.tieneCapitanAniosExperiencia(18))
                System.out.println(barco.toString());
            if (!existenBarcos)
                existenBarcos = true;
        }

        if (!existenBarcos)
            System.out.println("No se han encontrado barcos cuyos capitanes tengan +18 años de experiencia");
    }

    public double calcularCargaPromedioBarcosEnPosicionesPares() {
        double cargaTotal = 0.0;
        int cantidadBarcos = 0;
  
        for (Barco barco : this.barcos) {
            if (barco.estaEnPosicionPar()) {
                cargaTotal += barco.getCapacidad();
                cantidadBarcos++;
            }
        }
        if(cantidadBarcos != 0){
            return cargaTotal / cantidadBarcos;
        }
        return 0.0;
    }
}
