package Model.Managers;

/***
 * Rozhranie pre manažérov s defaultnými metódami
 */
public interface ManagerMethods {
    /***
     * definícia metódy pre pridanie konkrétneho pracovníka
     * @param name meno pracovníka
     * @param id id pracovníka
     */
    default void addSpecificWorker(String name, int id) {
        System.out.println("Cannot add specific worker.\n");
    }

    /***
     * definícia metódy pre pridanie pracovníka daného typu
     * @param type typ pracovníka
     * @param name meno pracovníka
     * @param id id pracovníka
     */
    default void addWorker(String type, String name, int id) {
        System.out.println("Cannot add custom worker.\n");
    }
}
