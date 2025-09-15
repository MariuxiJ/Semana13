

package com.mycompany.mavenproject1;

public class Mavenproject1 {

    
         static void calcularPromedio (double[][] temperaturas, String[] nombresCiudades) {
        for (int i = 0; i < temperaturas.length; i++) {
            double suma = 0.0;
            for (int j = 0; j < temperaturas[i].length; j++) {
                suma = suma + temperaturas[i][j];
            }
            double promedio = suma / temperaturas[i].length;
            System.out.println("El resultado es: " + promedio);
        }
    }

    public static void main(String[] args) {
        String[] ciudades = {"Quito", "Guayaquil", "Cuenca"};
        double[][] temperaturas = {
            {18.5, 19.0, 17.8, 18.2}, // Quito
            {26.0, 27.5, 28.0, 27.2}, // Guayaquil
            {15.0, 14.5, 15.2, 15.8}  // Cuenca
        };

        calcularPromedio(temperaturas, ciudades);
    }
}
