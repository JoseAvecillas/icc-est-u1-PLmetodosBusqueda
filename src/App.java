import controllers.PersonaController;
import models.Persona;
import views.ShowConsole;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Nombre: Jose Avecillas");

        ShowConsole sC = new ShowConsole();
        PersonaController pC = new PersonaController();
        Persona[] personas = new Persona[]{
            new Persona("Juan", 25),
            new Persona("Ana", 30),
            new Persona("Pedro", 20),
            new Persona("Luis", 28),
            new Persona("Carmen", 22),
            new Persona("Maria", 27),
            new Persona("Sofia", 24),

        };

        System.out.println("----------------------------");
        int edadbuscada = 27;
        pC.sortbyAge(personas);
        Persona encontrada = pC.findByAge(personas, edadbuscada);
        sC.showPersonResulti(encontrada, edadbuscada);
        System.out.println("------------------------------");

    }
}
