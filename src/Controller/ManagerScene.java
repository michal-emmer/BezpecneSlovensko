package Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

/***
 * Scéna, ktorá sa zobrazí po prihlásení niektorého z manažérov
 */
public class ManagerScene {

    // Tlačidlá

    /***
     * tlačidlo pre návrat na prihlasovaciu obrazovku
     * @param event
     * @throws IOException
     */
    public void backToStartScreen(ActionEvent event) throws IOException {
        Parent StartScreen = FXMLLoader.load(getClass().getResource("/View/StartScene.fxml"));
        Scene scene = new Scene(StartScreen);
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setTitle("Log in");
        stage.setScene(scene);
        stage.show();
        StartScene.setManager(null);
    }

    /***
     * tlačidlo pre otvorenie okna na pridanie nového zamestnanca
     * @throws IOException
     */
    public void addPerson() throws IOException {
        Parent addPersonScreen = FXMLLoader.load(getClass().getResource("/View/AddPersonScene.fxml"));
        Scene scene = new Scene(addPersonScreen);
        Stage stage = new Stage();  // pre otvorenie nového okna
        stage.setTitle("Add");
        stage.setScene(scene);
        stage.showAndWait();
    }

    /***
     * tlačidlo pre otvorenie okna s údajmi ohľadom vakcín
     * @throws IOException
     */
    public void vaccinesButton() throws IOException {
        Parent addPersonScreen = FXMLLoader.load(getClass().getResource("/View/VaccineScene.fxml"));
        Scene scene = new Scene(addPersonScreen);
        Stage stage = new Stage();  // pre otvorenie nového okna
        stage.setTitle("Vaccines");
        stage.setScene(scene);
        stage.showAndWait();
    }
}
