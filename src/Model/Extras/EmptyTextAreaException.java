package Model.Extras;

import javafx.scene.control.Alert;
/***
 * vlastná výnimka, vyhadzovaná v prípade prázdneho pola vo formulári pri pridávaní zamestnancov
 */
public class EmptyTextAreaException extends Exception {
    /***
     * konštruktor s chybovou hláškou ako argument
     * @param ErrorMessage chybová hláška
     */
    public EmptyTextAreaException(String ErrorMessage) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(ErrorMessage);
        alert.showAndWait();
    }
}
