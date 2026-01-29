package Model.Workers;

import Model.Products.Pfizer;
import Model.Products.Sputnik;
import Model.Products.Vaccine;
/***
 * zdedená trieda pre biochemika
 */
public class Biochemist extends Worker implements WorkerMethods {
    private int vaccinesPerSecond;          // unikátny atribút biochemika

    /***
     * // používa sa konštruktor abstraktnej nadtriedy Worker
     * @param name meno biochemika
     * @param id id biochemika
     */
    public Biochemist(String name, int id) {
        super(name, id);
    }

    /***
     * prekonaná metóda work, ktorá vracia modifikovaný čas výroby po odpracovaní daného pracovníka
     * @param w biochemik
     * @param v vakcína
     * @param time čas výroby
     * @return modifikovaný čas výroby po odpracovaní daného pracovníka
     */
    @Override
    public int work(Worker w, Vaccine v, int time) {
        // výpis s použítím lambda výrazu
        WorkerPrintf workerPrintf = () -> System.out.println("Biochemist " + w.getName() + " is manufacturing " + v.getName() + ". Type:" + v.getType() + " Min.age:" + v.getMinimalAge() + " Price:" + v.getPrice() + "\n");
        workerPrintf.write();
        // výpočet času výroby v závislosti od typu vakcíny a výkonu pracovníka
        if (v instanceof Sputnik) {
            time = time * (((Sputnik) v).getVectorFactor());
        }
        else if (v instanceof Pfizer) {
            time = time * (((Pfizer) v).getRnaFactor());
        }
        time = time / this.getVaccinesPerSecond();
        return time;
    }
    // Gettery, Settery
    public void setVaccinesPerSecond(int vaccinesPerSecond) {
        this.vaccinesPerSecond = vaccinesPerSecond;
    }
    public int getVaccinesPerSecond() {
        return vaccinesPerSecond;
    }
}
