package Model.Workers;

/***
 * abstraktná trieda Worker navrchu hierarchie dedenia
 */
public abstract class Worker {
    private final String name;
    private final int id;

    /***
     * konštruktor, ktorý používajú všetci zdedení pracovníci
     * @param name meno pracovníka
     * @param id id pracovníka
     */
    public Worker(String name, int id) {
        this.name = name;
        this.id = id;
    }
    // Gettery
    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

}
