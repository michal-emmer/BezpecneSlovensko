package Model.Managers;

import Model.Workers.Biochemist;
import java.util.Random;
import java.util.ArrayList;

/***
 * zdedená trieda pre manažéra výroby
 */
public class ManufactureManager extends Manager implements ManagerMethods {
    private static final ArrayList<Biochemist> biochemists = new ArrayList<>();   // spájaný zoznam biochemikov - agregácia

    /***
     * používa sa konštruktor abstraktnej nadtriedy Manager
     * @param name meno manažéra
     */
    public ManufactureManager(String name) {
        super(name);
    }

    /***
     * prekonaná metóda pre pridanie biochemika
     * @param name meno biochemika
     * @param id id biochemika
     */
    @Override
    public void addSpecificWorker(String name, int id) {
        // vytvorenie inštancie biochemika
        Biochemist biochemist = new Biochemist(name, id);
        // priradenie náhodnej hodnoty v intervale do atribútu
        Random random = new Random();
        biochemist.setVaccinesPerSecond(random.nextInt(10) + 1);        // rychlost vyroby vakcin bude nahodne cislo od 1 po 10
        // pridanie do spájaného zoznamu biochemikov
        biochemists.add(biochemist);
        System.out.println("Biochemist " + biochemist.getName() + " with ID value " + biochemist.getId() + " was added.\n");
        System.out.println("Can manufacture " + biochemist.getVaccinesPerSecond() + " vaccines per second.\n");
    }

    /***
     * getter pre spájaný zoznam
     * @return spájaný zoznam biochemikov
     */
    public static ArrayList<Biochemist> getBiochemists() {
        return biochemists;
    }
}
