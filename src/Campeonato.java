import java.util.ArrayList;

public class Campeonato {
    public static void main(String[] args) {

        ArrayList<CocheDeCarrera> coches = new ArrayList<>();

        // prototipos
        coches.add(new PrototipoLM("nissan", "gr00", 330, true));
        coches.add(new PrototipoLM("chevrolet", "9X8", 325, false));


        coches.add(new GranTurismo("kia", "911 GT3", 300, 50));
        coches.add(new GranTurismo("ñuñiki", "488 GTE", 305, 45));

       //polimorfismo
        for (CocheDeCarrera coche : coches) {
            coche.mostrarDatos();
            coche.competir();

        }
    }
}