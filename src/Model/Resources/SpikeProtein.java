package Model.Resources;

import java.io.Serializable;

/***
 * trieda pre surovinu SpikeProtein
 */
public class SpikeProtein implements Serializable {
    private final int price = 18;       // unikátny atribút suroviny SpikeProtein
    // getter
    public int getPrice() {
        return price;
    }
}
