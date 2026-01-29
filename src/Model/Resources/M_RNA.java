package Model.Resources;

import java.io.Serializable;

/***
 * trieda pre surovinu M_RNA
 */
public class M_RNA implements Serializable {
    private final int price = 12;   // unikátny atribút suroviny M_RNA
    // Getter
    public int getPrice() {
        return price;
    }
}
