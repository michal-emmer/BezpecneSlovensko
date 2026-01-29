package Model.Workers;

import Model.Products.Pfizer;
import Model.Products.Sputnik;
import Model.Products.Vaccine;

/***
 * zdedená trieda pre lekára
 */
public class Medic extends Worker implements WorkerMethods {
    private int testsPerSecond;             // unikátny atribút lekára

    /***
     * používa sa konštruktor abstraktnej nadtriedy Worker
     * @param name meno lekára
     * @param id id lekára
     */
    public Medic(String name, int id) {
        super(name, id);
    }

    /***
     * prekonaná metóda work, ktorá vracia modifikovaný čas testovania po odpracovaní daného pracovníka
     * @param w lekár
     * @param v vakcína
     * @param time čas testovania
     * @return modifikovaný čas testovania po odpracovaní daného pracovníka
     */
    @Override
    public int work(Worker w, Vaccine v, int time) {
        // výpis s použítím lambda výrazu
        WorkerPrintf workerPrintf = () -> System.out.println("Medic " + w.getName() + " is testing " + v.getName() + ". Type:" + v.getType() + " Min.age:" + v.getMinimalAge() + " Price:" + v.getPrice() + "\n");
        workerPrintf.write();
        // výpočet času testovania v závislosti od typu vakcíny a výkonu pracovníka
        if (v instanceof Sputnik) {
            time = time * (((Sputnik) v).getVectorFactor());
        }
        else if (v instanceof Pfizer) {
            time = time * (((Pfizer) v).getRnaFactor());
        }
        time = time / this.testsPerSecond;
        return time;
    }
    // Gettery, Settery
    public void setTestsPerSecond(int testsPerSecond) {
        this.testsPerSecond = testsPerSecond;
    }
    public int getTestsPerSecond() {
        return testsPerSecond;
    }
}
