package Model.Products;

import Model.Resources.M_RNA;
import java.util.Random;

/***
 * zdedená trieda pre vakcínu Pfizer
 */
public class Pfizer extends RNA_Vaccine {
    private final int rnaFactor;    // unikátny atribút vakcíny Pfizer

    /***
     * pre nastavenie zdedených atribútov sa používa konštruktor abstraktnej nadtriedy RNA_Vaccine
     * @param type typ vakcíny
     * @param name názov vakcíny
     * @param minimalAge minimálny vek
     * @param price cena
     */
    public Pfizer(String type, String name,int minimalAge, int price) {
        super(type,name,minimalAge,price);
        this.setMrna(new M_RNA());
        // priradenie náhodnej hodnoty v intervale do atribútu
        Random random = new Random();
        this.rnaFactor = random.nextInt(20) + 1;
    }

    /***
     * Getter
     * @return vracia rnaFactor
     */
    public int getRnaFactor() {
        return rnaFactor;
    }
}
