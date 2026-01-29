package Model.Products;

import Model.Resources.SpikeProtein;
import java.util.Random;

/***
 * zdedená trieda pre vakcínu Sputnik
 */
public class Sputnik extends VectorVaccine {
    private final int vectorFactor;         // unikátny atribút vakcíny Sputnik

    /***
     * pre nastavenie zdedených atribútov sa používa konštruktor abstraktnej nadtriedy VectorVaccine
     * @param type typ vakcíny
     * @param name názov vakcíny
     * @param minimalAge minimálny vek
     * @param price cena
     */
    public Sputnik(String type, String name, int minimalAge, int price) {
        super(type,name, minimalAge,price);
        // priradenie náhodnej hodnoty v intervale do atribútu
        Random random = new Random();
        this.vectorFactor = random.nextInt(20) + 1;
        this.setSpikeProtein(new SpikeProtein());
    }

    /***
     * Getter pre vektorový faktor
     * @return vektorový faktor
     */
    public int getVectorFactor() {
        return vectorFactor;
    }
}
