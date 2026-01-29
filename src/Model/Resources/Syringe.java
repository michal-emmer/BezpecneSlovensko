package Model.Resources;

import java.io.Serializable;

/***
 * trieda pre surovinu Syringe (injekčná striekačka)
 */
public class Syringe implements Serializable {
    private final int price = 5;        // unikátny atribút suroviny Syringe
    // Getter
    public int getPrice() {
        return price;
    }
}
