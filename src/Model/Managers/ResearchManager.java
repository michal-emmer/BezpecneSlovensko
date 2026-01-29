package Model.Managers;

import Model.Workers.Scientist;
import java.util.ArrayList;
import java.util.Random;

/***
 * zdedená trieda pre manažéra výskumu
 */
public class ResearchManager extends Manager implements ManagerMethods {
    private static final ArrayList<Scientist> scientists = new ArrayList<>();     // spájaný zoznam výskumníkov - agregácia
    /***
     * používa sa konštruktor abstraktnej nadtriedy Manager
     * @param name meno manažéra
     */
    public ResearchManager(String name) {
        super(name);
    }

    /***
     * prekonaná metóda pridania výskumníka
     * @param name meno výskumníka
     * @param id id výskumníka
     */
    @Override
    public void addSpecificWorker(String name, int id) {
        // vytvorenie inštancie výskumníka
        Scientist scientist = new Scientist(name, id);
        // priradenie náhodnej hodnoty v intervale do atribútu
        Random random = new Random();
        scientist.setResearchPointsPerSecond((random.nextInt(20) + 1));        // pocet bodov vyskumu bude nahodne cislo od 1 po 20
        // pridanie do spájaného zoznamu výskumníkov
        scientists.add(scientist);
        System.out.println("Scientist " + scientist.getName() + " with ID value " + scientist.getId() + " was added.\n");
        System.out.println("Can generate " + scientist.getResearchPointsPerSecond() + " research points per second.\n");
    }

    /***
     * getter pre spájaný zoznam
     * @return spájaný zoznam výskumníkov
     */
    public static ArrayList<Scientist> getScientists() {
        return scientists;
    }
}
