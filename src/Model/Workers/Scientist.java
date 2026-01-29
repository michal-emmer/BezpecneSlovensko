package Model.Workers;

import Model.Products.Pfizer;
import Model.Products.Sputnik;
import Model.Products.Vaccine;

/***
 * zdedená trieda pre výskumníka
 */
public class Scientist extends Worker implements WorkerMethods {
    private int researchPointsPerSecond;                // unikátny atribút výskumníka

    /***
     * používa sa konštruktor abstraktnej nadtriedy Worker
     * @param name meno výskumníka
     * @param id id výskumníka
     */
    public Scientist(String name, int id) {
        super(name, id);
    }

    /***
     * prekonaná metóda work, ktorá vracia modifikovaný čas výskumu po odpracovaní daného pracovníka
     * @param w výskumník
     * @param v vakcína
     * @param time čas výskumu
     * @return modifikovaný čas výskumu po odpracovaní daného pracovníka
     */
    @Override
    public int work(Worker w, Vaccine v, int time) {
        // výpis s použítím lambda výrazu
        WorkerPrintf workerPrintf = () -> System.out.println("Scientist " + w.getName() + " is performing scientific operations on " + v.getName() + ". Type:" + v.getType() + " Min.age:" + v.getMinimalAge() + " Price:" + v.getPrice() + "\n");
        workerPrintf.write();
        // výpočet času výskumu v závislosti od typu vakcíny a výkonu pracovníka
        if (v instanceof Sputnik) {
            time = time * (((Sputnik) v).getVectorFactor());
        }
        else if (v instanceof Pfizer) {
            time = time * (((Pfizer) v).getRnaFactor());
        }
        time = time / this.researchPointsPerSecond;
        return time;
    }
    // Gettery, Settery
    public void setResearchPointsPerSecond(int researchPointsPerSecond) {
        this.researchPointsPerSecond = researchPointsPerSecond;
    }
    public int getResearchPointsPerSecond() {
        return researchPointsPerSecond;
    }
}
