package Model.Products;

import Model.Resources.Syringe;
import Model.Extras.ProgressThread;
import java.io.Serializable;

/***
 * abstraktná trieda Vaccine navrchu hierarchie dedenia
 */
public abstract class Vaccine implements Serializable, VaccineMethods {
    private String name;
    private String type;
    private final Syringe syringe;      // agregácia - obsahuje objekt - injekčnú striekačku
    private boolean researched = false;
    private boolean tested = false;
    private boolean manufactured = false;
    private int price;
    private String progress = "0/3";    // fáza výroby
    private final int minimalAge;
    private final int researchTime;     // čas výskumu
    private final int testingTime;      // čas testovania
    private final int manufactureTime;  // čas výroby

    /***
     * konštruktor, ktorý používajú všetky zdedené triedy
     * @param type typ vakcíny
     * @param name názov vakcíny
     * @param minimalAge minimálny vek
     * @param price cena
     */
    public Vaccine(String type, String name, int minimalAge, int price) {
        this.type = type;
        this.name = name;
        this.minimalAge = minimalAge;
        this.price = price;
        this.syringe = new Syringe();
        this.researchTime = minimalAge * price;
        this.testingTime = minimalAge / (price + 1);
        this.manufactureTime = this.researchTime * this.testingTime;
    }

    /***
     * prekonaná metóda volaná počas procesu výskumu
     * @param researchTime čas výskumu
     */
    @Override
    public void research(int researchTime) {
        ProgressThread progressThread = new ProgressThread(researchTime);
        progressThread.start();
    }

    /***
     * prekonaná metóda volaná počas procesu testovania
     * @param testingTime čas testovania
     */
    @Override
    public void test(int testingTime) {
        ProgressThread progressThread = new ProgressThread(testingTime);
        progressThread.start();
    }

    /***
     * prekonaná metóda volaná počas procesu výroby
     * @param manufactureTime čas výroby
     */
    @Override
    public void manufacture(int manufactureTime) {
        ProgressThread progressThread = new ProgressThread(manufactureTime);
        progressThread.start();
    }
    // Gettery, Settery

    /***
     * Getter vyskúmania vakcíny
     * @return pravda/nepravda
     */
    public boolean isResearched() {
        return researched;
    }

    /***
     * Setter výskumania vakcíny
     * @param researched true
     */
    public void setResearched(boolean researched) {
        this.researched = researched;
    }

    /***
     * Getter otestovania vakcíny
     * @return pravda/nepravda
     */

    public boolean isTested() {
        return tested;
    }

    /***
     * Setter otestovania vakcíny
     * @param tested true
     */
    public void setTested(boolean tested) {
        this.tested = tested;
    }

    /***
     * Getter vyrobenia vakcíny
     * @return pravda/nepravda
     */
    public boolean isManufactured() {
        return manufactured;
    }

    /***
     * Setter vyrobenia vakcíny
     * @param manufactured true
     */
    public void setManufactured(boolean manufactured) {
        this.manufactured = manufactured;
    }

    /***
     * Getter ceny vakcíny
     * @return cena
     */
    public int getPrice() {
        return price;
    }

    /***
     * Setter ceny vakcíny
     * @param price cena
     */
    public void setPrice(int price) {
        this.price = price;
    }

    /***
     * Getter minimálneho veku
     * @return minimálny vek
     */
    public int getMinimalAge() {
        return minimalAge;
    }

    /***
     * Getter fázy výroby
     * @return fáza výroby
     */
    public String getProgress() {
        return progress;
    }

    /***
     * Setter fázy výroby
     * @param progress fáza výroby
     */
    public void setProgress(String progress) {
        this.progress = progress;
    }

    /***
     * Getter názvu vakcíny
     * @return meno
     */
    public String getName() {
        return name;
    }

    /***
     * Setter názvu vakcíny
     * @param name meno
     */
    public void setName(String name) {
        this.name = name;
    }

    /***
     * Getter typu vakcíny
     * @return typ
     */
    public String getType() {
        return type;
    }

    /***
     * Setter typu vakcíny
     * @param type typ
     */
    public void setType(String type) {
        this.type = type;
    }

    /***
     * Getter pre striekačku
     * @return striekačka
     */
    public Syringe getSyringe() {
        return syringe;
    }

    /***
     * Getter pre čas výskumu
     * @return čas výskumu
     */
    public int getResearchTime() {
        return researchTime;
    }
    /***
     * Getter pre čas testovania
     * @return čas testovania
     */
    public int getTestingTime() {
        return testingTime;
    }
    /***
     * Getter pre čas výroby
     * @return čas výroby
     */
    public int getManufactureTime() {
        return manufactureTime;
    }
}
