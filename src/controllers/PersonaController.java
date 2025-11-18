package controllers;

import models.Persona;

public class PersonaController {
    
    public void sortbyAge(Persona[] personas){
        boolean swapped;
        for (int i = 0; i < personas.length - 1; i++) {
            swapped = false;
            for (int j = 0; j < personas.length -1 - i; j++) {
                if (personas[j].getEdad() > personas[j+1].getEdad()) {
                    Persona temp = personas[j];
                    personas[j] = personas[j + 1];
                    personas[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }


    public Persona findByAge(Persona[] personas, int edad){
        int izquierda= 0 ;
        int derecha = personas.length -1 ;
        while (izquierda <= derecha) {
            int medio= izquierda + (derecha - izquierda) / 2;
            int valorcentral = personas[medio].getEdad();

            for (Persona p : personas) {
                System.out.print(p.getEdad() + " | ");
            }
            System.out.println();

            String linea = "bajo=" + izquierda +
                       "   alto=" + derecha +
                       "   centro=" + medio +
                       "   valorCentro=" + valorcentral;

            if (valorcentral == edad) {
                System.out.println(linea + "--> ENCONTRADO");
                return personas[medio];
            }
            if (valorcentral < edad) {
                System.out.println(linea + "--> DERECHA");
                izquierda = medio +1;
            }else {
                System.out.println(linea + "--> IZQUIERDA");
                derecha = medio -1;
            }
        }
        return null;
    }
}
