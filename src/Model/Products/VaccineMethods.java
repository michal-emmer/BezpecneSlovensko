package Model.Products;

/***
 * rozhranie s metódami pre vakcíny
 */
public interface VaccineMethods {
    /***
     * definícia metódy výskumu
     * @param researchTime čas výskumu
     */
    void research(int researchTime);

    /***
     * definícia metódy testovania
     * @param testingTime čas testovania
     */
    void test(int testingTime);

    /***
     * definícia metódy výroby
     * @param manufactureTime čas výroby
     */
    void manufacture(int manufactureTime);
}
