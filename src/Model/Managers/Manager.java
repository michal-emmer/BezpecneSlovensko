package Model.Managers;

/***
 * abstraktná trieda Manager navrchu hierarchie dedenia
 */
public abstract class Manager {
    private final String name;

    /***
     * konštruktor, ktorý používajú všetci zdedení manažéri
     * @param name meno manažéra
     */
    public Manager (String name) {
        this.name = name;
    }

    /***
     * Getter mena manažéra
     * @return meno manažéra
     */
    public String getName() {
        return name;
    }
}
