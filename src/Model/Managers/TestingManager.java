package Model.Managers;

import Model.Workers.Medic;
import java.util.ArrayList;
import java.util.Random;

/***
 * zdedená trieda pre manažéra testovania
 */
public class TestingManager extends Manager implements ManagerMethods {
    private static final ArrayList<Medic> medics = new ArrayList<>();     // spájaný zoznam výskumníkov - agregácia

    /***
     * používa sa konštruktor abstraktnej nadtriedy Manager
     * @param name meno manažéra
     */
    public TestingManager(String name) {
        super(name);
    }

    /***
     * prekonaná metóda pridania lekára
     * @param name meno lekára
     * @param id id lekára
     */
    @Override
    public void addSpecificWorker(String name, int id) {
        // vytvorenie inštancie lekára
        Medic medic = new Medic(name, id);
        // priradenie náhodnej hodnoty v intervale do atribútu
        Random random = new Random();
        medic.setTestsPerSecond((random.nextInt(80) + 20));        // pocet testov bude nahodne cislo od 20 po 100
        // pridanie do spájaného zoznamu lekárov
        medics.add(medic);
        System.out.println("Medic " + medic.getName() + " with ID value " + medic.getId() + " was added.\n");
        System.out.println("Can perform " + medic.getTestsPerSecond() + " tests per second.\n");
    }

    /***
     * getter pre spájaný zoznam
     * @return spájaný zoznam výskumníkov
     */
    public static ArrayList<Medic> getMedics() {
        return medics;
    }
}
