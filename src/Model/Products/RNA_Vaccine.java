package Model.Products;

import Model.Resources.M_RNA;

/***
 * zdedená trieda pre typ vakcíny RNA
 */
public abstract class RNA_Vaccine extends Vaccine {
    private M_RNA mrna;         // unikátny atribút RNA vakcíny

    /***
     * pre nastavenie zdedených atribútov sa používa konštruktor abstraktnej nadtriedy Vaccine
     * @param type typ vakcíny
     * @param name názov vakcíny
     * @param minimalAge minimálny vek
     * @param price cena
     */
    public RNA_Vaccine(String type, String name, int minimalAge, int price) {
        super(type, name, minimalAge, price);
    }

    /***
     * Setter pre M_RNA
     * @param mrna M_RNA surovina
     */
    public void setMrna(M_RNA mrna) {
        this.mrna = mrna;
    }

    /***
     * Getter pre M_RNA
     * @return M_RNA surovina
     */
    public M_RNA getMrna() {
        return mrna;
    }
}
