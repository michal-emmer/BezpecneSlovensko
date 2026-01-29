package Model.Managers;

import Model.Products.Pfizer;
import Model.Products.Sputnik;
import Model.Products.Vaccine;
import Model.Workers.Biochemist;
import Model.Workers.Medic;
import Model.Workers.Scientist;
import java.util.Random;

/***
 * zdedená trieda pre hlavného manažéra
 */
public class GeneralManager extends Manager implements ManagerMethods {
    /***
     * používa sa konštruktor abstraktnej nadtriedy Manager
     * @param name meno manažéra
     */
    public GeneralManager(String name) {
        super(name);
    }

    /***
     * prekonaná metóda pridania pracovníka (môže pridať všetky typy zamestnancov)
     * @param type typ pracovníka
     * @param name meno pracovníka
     * @param id id pracovníka
     */
    @Override
    public void addWorker(String type, String name, int id) {
        // podľa typu zamestnanca sa pridá zamestnanec do daného spájaného zoznamu
        switch (type) {
            case "Scientist": {
                // vytvorenie inštancie výskumníka
                Scientist scientist = new Scientist(name, id);
                // priradenie náhodnej hodnoty v intervale do atribútu
                Random random = new Random();
                scientist.setResearchPointsPerSecond((random.nextInt(20) + 1));        // pocet bodov vyskumu bude nahodne cislo od 1 po 20
                // pridanie do spájaného zoznamu výskumníkov
                ResearchManager.getScientists().add(scientist);
                System.out.println("Scientist " + scientist.getName() + " with ID value " + scientist.getId() + " was added.\n");
                System.out.println("Can generate " + scientist.getResearchPointsPerSecond() + " research points per second.\n");
                break;
            }
            case "Medic": {
                // vytvorenie inštancie lekára
                Medic medic = new Medic(name, id);
                // priradenie náhodnej hodnoty v intervale do atribútu
                Random random = new Random();
                medic.setTestsPerSecond((random.nextInt(80) + 20));        // pocet testov bude nahodne cislo od 20 po 100
                // pridanie do spájaného zoznamu lekárov
                TestingManager.getMedics().add(medic);
                System.out.println("Medic " + medic.getName() + " with ID value " + medic.getId() + " was added.\n");
                System.out.println("Can perform " + medic.getTestsPerSecond() + " tests per second.\n");
                break;
            }
            case "Biochemist": {
                // vytvorenie inštancie biochemika
                Biochemist biochemist = new Biochemist(name, id);
                // priradenie náhodnej hodnoty v intervale do atribútu
                Random random = new Random();
                biochemist.setVaccinesPerSecond(random.nextInt(10) + 1);        // rychlost vyroby vakcin bude nahodne cislo od 1 po 10
                // pridanie do spájaného zoznamu biochemikov
                ManufactureManager.getBiochemists().add(biochemist);
                System.out.println("Biochemist " + biochemist.getName() + " with ID value " + biochemist.getId() + " was added.\n");
                System.out.println("Can manufacture " + biochemist.getVaccinesPerSecond() + " vaccines per second.\n");
                break;
            }
        }
    }

    /***
     * metóda pre výpočet konečnej ceny vakcíny v závislosti od vakcíny
     * @param v vakcína, ktorej cena sa počíta
     * @return vypočítaná cena
     */
    public int calculatePrice(Vaccine v) {
        if (v instanceof Sputnik) {
            return ((Sputnik) v).getSpikeProtein().getPrice() + v.getSyringe().getPrice() + v.getPrice();
        }
        else if (v instanceof Pfizer) {
            return ((Pfizer) v).getMrna().getPrice() + v.getSyringe().getPrice() + v.getPrice();
        }
        // defaultná návratová hodnota
        return 0;
    }
}
