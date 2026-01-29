package Controller;

import Model.Managers.*;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

/***
 * Prihlasovacia a zároven spustiteľná úvodná scéna, ktorá sa zobrazí po spustení aplikácie
 */
public class StartScene extends Application {
    // tu sú vytvorení manažéri
    /***
     * vytvorený hlavný manažér!
     */
    GeneralManager GenMan = new GeneralManager("General");
    /***
     * vytvorený manažér výskumu
     */
    ResearchManager ResMan = new ResearchManager("Researcher");
    /***
     * vytvorený manažér testovania
     */
    TestingManager TestMan = new TestingManager("Tester");
    /***
     * vytvorený manažér výroby
     */
    ManufactureManager ManMan = new ManufactureManager("Manufacturer");

    // táto premenná slúži na identifikáciu prihláseného používateľa
    private static Manager manager;

    /***
     * načítanie prvej scény
     * @param stage
     * @throws Exception
     */
    @Override
    public void start(Stage stage) throws Exception {
        Parent startScreen = FXMLLoader.load(getClass().getResource("/View/StartScene.fxml"));
        stage.setTitle("Log in");
        Scene scene = new Scene(startScreen);
        stage.setScene(scene);
        stage.show();
    }

    // Tlačidlá

    /***
     * tlačidlo pre prihlásenie ako hlavný manažér
     * @param event
     * @throws IOException
     */
    public void loginAsGeneralManager(ActionEvent event) throws IOException {
        Parent GeneralManagerScreen = FXMLLoader.load(getClass().getResource("/View/ManagerScene.fxml"));
        Scene scene = new Scene(GeneralManagerScreen);
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        setManager(GenMan);
        stage.setTitle(GenMan.getName());
        stage.setScene(scene);
        stage.show();
    }

    /***
     * tlačidlo pre prihlásenie ako manažér výskumu
     * @param event
     * @throws IOException
     */
    public void loginAsResearchManager(ActionEvent event) throws IOException {
        Parent ResearchManagerScreen = FXMLLoader.load(getClass().getResource("/View/ManagerScene.fxml"));
        Scene scene = new Scene(ResearchManagerScreen);
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        setManager(ResMan);
        stage.setTitle(ResMan.getName());
        stage.setScene(scene);
        stage.show();
    }

    /***
     * tlačidlo pre prihlásenie ako manažér testovania
     * @param event
     * @throws IOException
     */
    public void loginAsTestingManager(ActionEvent event) throws IOException {
        Parent TestingManagerScreen = FXMLLoader.load(getClass().getResource("/View/ManagerScene.fxml"));
        Scene scene = new Scene(TestingManagerScreen);
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        setManager(TestMan);
        stage.setTitle(TestMan.getName());
        stage.setScene(scene);
        stage.show();
    }

    /***
     * tlačidlo pre prihlásenie ako manažér výroby
     * @param event
     * @throws IOException
     */
    public void loginAsManufactureManager(ActionEvent event) throws IOException {
        Parent ManufactureManagerScreen = FXMLLoader.load(getClass().getResource("/View/ManagerScene.fxml"));
        Scene scene = new Scene(ManufactureManagerScreen);
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        setManager(ManMan);
        stage.setTitle(ManMan.getName());
        stage.setScene(scene);
        stage.show();
    }

    // Pomocné funkcie

    /***
     * funkcia pre nastavenie prihláseného manažéra
     * @param manager manažér
     */
    public static void setManager(Manager manager) {
        StartScene.manager = manager;
    }

    /***
     * funkcia pre zistenie prihláseného manažéra
     * @return
     */
    public static Manager getManager() {
        return manager;
    }

    /***
     * Spúšťač celého programu
     * @param args
     */
    public static void main(String[] args) {
        launch(args);
    }
}
