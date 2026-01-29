package Controller;

import Model.Extras.EmptyTextAreaException;
import Model.Managers.GeneralManager;
import Model.Managers.ManufactureManager;
import Model.Managers.ResearchManager;
import Model.Managers.TestingManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import java.net.URL;
import java.util.ResourceBundle;

/***
 * Scéna pre pridanie zamestnanca
 */
public class AddPersonScene implements Initializable {
    @FXML private TextField nameArea;
    @FXML private TextField idArea;
    @FXML private ChoiceBox<String> typeOfEmployee;

    /***
     * pred spustením sa inicializuje podľa toho, ktorý manažér je prihlásený
     * @param location
     * @param resources
     */
    // hlavný manažér môže pridať všetky typy zamestnancov, ostatní manažéri iba svojich zamestnancov
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        if (StartScene.getManager() instanceof GeneralManager) {
            typeOfEmployee.setValue("Scientist");
            typeOfEmployee.getItems().addAll("Scientist", "Medic", "Biochemist");
        }
        else if (StartScene.getManager() instanceof ResearchManager) {
            typeOfEmployee.setValue("Scientist");
            typeOfEmployee.getItems().add("Scientist");
        }
        else if (StartScene.getManager() instanceof TestingManager) {
            typeOfEmployee.setValue("Medic");
            typeOfEmployee.getItems().add("Medic");
        }
        else if (StartScene.getManager() instanceof ManufactureManager) {
            typeOfEmployee.setValue("Biochemist");
            typeOfEmployee.getItems().add("Biochemist");
        }
    }

    // Tlačidlá

    /***
     * tlačidlo pre pridanie zamestnanca do príslušného poľa a následné zatvorenie okna
     * @param event
     * @throws EmptyTextAreaException
     */
    public void addButtonPushed(ActionEvent event) throws EmptyTextAreaException {
        try {
            if (StartScene.getManager() instanceof GeneralManager) {
                ((GeneralManager) StartScene.getManager()).addWorker(typeOfEmployee.getValue(), nameArea.getText(), Integer.parseInt(idArea.getText()));
            }
            else if (StartScene.getManager() instanceof ResearchManager) {
                ((ResearchManager) StartScene.getManager()).addSpecificWorker(nameArea.getText(), Integer.parseInt(idArea.getText()));
            }
            else if (StartScene.getManager() instanceof TestingManager) {
                ((TestingManager) StartScene.getManager()).addSpecificWorker(nameArea.getText(), Integer.parseInt(idArea.getText()));
            }
            else if (StartScene.getManager() instanceof ManufactureManager) {
                ((ManufactureManager) StartScene.getManager()).addSpecificWorker(nameArea.getText(), Integer.parseInt(idArea.getText()));
            }
            ((Stage) (((Button) event.getSource()).getScene().getWindow())).close();
        }
        catch (NumberFormatException e) {
            // v prípade prázdneho pola vo formulári sa vyhodí vlastná výnimka
            throw new EmptyTextAreaException("Name or ID is empty!");
        }
    }

    /***
     * tlačidlo zavretia okna
     * @param event
     */
    public void closeButtonPushed(ActionEvent event) {
        ((Stage)(((Button)event.getSource()).getScene().getWindow())).close();
    }

    // Pomocné funkcie

    /***
     * funkcia, ktorá skonzumuje iné znaky ako čísla (používa sa pri ID zamestnanca)
     * @param event
     */
    public void idAreaOnKeyTyped(KeyEvent event) {
        if (!event.getCharacter().matches("[0-9]")) {
            event.consume();
        }
    }

    /***
     * funkcia, ktorá skonzumuje iné znaky ako veľké a malé písmená abecedy + medzera (používa sa pre meno zamestnanca)
     * @param event
     */
    public void nameAreaOnKeyTyped(KeyEvent event) {            // su povolene iba pismena bez diakritiky a medzera
        if (!(event.getCharacter().matches("[a-z]") || (event.getCharacter().matches("[A-Z]")) || (event.getCharacter().matches(" ")))) {
            event.consume();
        }
    }
}
