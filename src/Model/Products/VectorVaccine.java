package Model.Products;

import Model.Resources.SpikeProtein;

/***
 * zdedená trieda pre typ vektorovej vakcíny
 */
public abstract class VectorVaccine extends Vaccine {
    private SpikeProtein spikeProtein;      // unikátny atribút vektorovej vakcíny

    /***
     * pre nastavenie zdedených atribútov sa používa konštruktor abstraktnej nadtriedy Vaccine
     * @param type typ vakcíny
     * @param name názov vakcíny
     * @param minimalAge minimálny vek
     * @param price cena
     */
    public VectorVaccine(String type, String name, int minimalAge, int price) {
        super(type, name, minimalAge, price);
    }

    /***
     * Setter pre Spike proteín
     * @param spikeProtein Spike proteín - surovina
     */
    public void setSpikeProtein(SpikeProtein spikeProtein) {
        this.spikeProtein = spikeProtein;
    }

    /***
     * Getter pre Spike proteín
     * @return Spike proteín - surovina
     */
    public SpikeProtein getSpikeProtein() {
        return spikeProtein;
    }
}