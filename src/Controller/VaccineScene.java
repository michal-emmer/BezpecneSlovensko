package Controller;

import Model.Managers.GeneralManager;
import Model.Managers.ManufactureManager;
import Model.Managers.ResearchManager;
import Model.Managers.TestingManager;
import Model.Products.Pfizer;
import Model.Products.Sputnik;
import Model.Products.Vaccine;
import Model.Workers.Biochemist;
import Model.Workers.Medic;
import Model.Workers.Scientist;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import java.io.*;
import java.net.URL;
import java.util.ResourceBundle;

import static Model.Managers.ResearchManager.getScientists;
import static Model.Managers.TestingManager.getMedics;

/***
 * Scéna pre manipuláciu s vakcínami
 */
public class VaccineScene implements Initializable {

    @FXML private ChoiceBox<String> typeOfVaccine;
    @FXML private TextField vaccine;
    @FXML private TextField minimalAge;
    @FXML private TextField price;
    @FXML private TableView<Vaccine> vaccineTableView;
    @FXML private TableColumn<Vaccine, String> typeOfVaccineCollumn;
    @FXML private TableColumn<Vaccine, String> nameOfVaccineCollumn;
    @FXML private TableColumn<Vaccine, Integer> minimalAgeCollumn;
    @FXML private TableColumn<Vaccine, Integer> priceCollumn;
    @FXML private TableColumn<Vaccine, String> progressCollumn;
    @FXML private Button startResearchButton;
    @FXML private Button startTestingButton;
    @FXML private Button startManufactureButton;
    @FXML private Button distributeButton;
    @FXML private Button addButton;

    /***
     * pred spustením sa inicializuje podľa toho, či je prihlásený hlavný manažér, ktorý ako jediný má oprávnenie pridávať vakcíny
     * @param location
     * @param resources
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        if (StartScene.getManager() instanceof GeneralManager) {
            typeOfVaccine.getItems().addAll("Vector Vaccine", "RNA Vaccine");
            typeOfVaccine.setValue("Vector Vaccine");
        }
        // ostatní manažéri majú tento ovládací prvok zablokovaný
        else {
            typeOfVaccine.setDisable(true);
            vaccine.setDisable(true);
            minimalAge.setDisable(true);
            price.setDisable(true);
            addButton.setDisable(true);
        }

        // definícia stĺpcov tabuľky
        typeOfVaccineCollumn.setCellValueFactory(new PropertyValueFactory<>("type"));
        nameOfVaccineCollumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        minimalAgeCollumn.setCellValueFactory(new PropertyValueFactory<>("minimalAge"));
        priceCollumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        progressCollumn.setCellValueFactory(new PropertyValueFactory<>("progress"));

        vaccineTableView.setItems(getVaccines());

        // defaultné zablokovanie tlačidiel pre proces výroby
        this.startResearchButton.setDisable(true);
        this.startTestingButton.setDisable(true);
        this.startManufactureButton.setDisable(true);
        this.distributeButton.setDisable(true);

        // deserializácia prvkov z tabuľky
        try {
            deserialize();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // Tlačidlá

    /***
     * tlačidlo zatvorenia okna s následnou serializáciou
     * @param event
     */
    public void closeButtonPushed(ActionEvent event) {
        ((Stage)(((Button)event.getSource()).getScene().getWindow())).close();
        serialize();
    }

    /***
     * tlačidlo pridania vakcíny do tabuľky
     */
    public void addButtonPushed() {
        // v prípade, že niektoré pole formuláru zostalo nevyplnené, vyhodí sa alert
        if (minimalAge.getText().trim().isEmpty() || price.getText().trim().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Minimal age or price is empty!");
            alert.showAndWait();
        }
        // ak sú všetky polia formuláru vyplnené správne, vakcína sa pridá do tabuľky
        else {
            addNewVaccineToTableView();
            minimalAge.setText("");
            price.setText("");
        }
    }

    /***
     * tlačidlo pre začatie výskumu vakcíny
     */
    public void startResearchButtonPushed() {
        // v prípade, že nie sú pridaní žiadni výskumníci, vyhodí sa výnimka
        if (getScientists().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("No scientists, cannot perform research!");
            alert.showAndWait();
        }
        else {
            // nad všetkými výskumníkmi sa zavolá metóda work
            int researchTime = getSelectedItem().getResearchTime();
            for (Scientist s: getScientists()) {
               researchTime = s.work(s, getSelectedItem(), researchTime);
            }
            // po cykle sa zavolá s vybranou vakcínou metóda research
            getSelectedItem().research(researchTime);
            // na záver sa zobrazí informačné okno
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("");
            alert.setHeaderText(null);
            alert.setContentText("Doing research on " + getSelectedItem() + " for " + researchTime + " seconds.");
            alert.showAndWait();
            getSelectedItem().setResearched(true);
            getSelectedItem().setProgress("1/3");
            // refresh tabuľky
            vaccineTableView.getColumns().get(0).setVisible(false);
            vaccineTableView.getColumns().get(0).setVisible(true);
            // pomocná funkcia pre nastavenie tlačidiel
            handleButtons();
        }
    }

    /***
     * tlačidlo pre začatie testovania vakcíny
     */
    public void startTestingButtonPushed() {
        // v prípade, že nie sú pridaní žiadni lekári, vyhodí sa výnimka
        if (getMedics().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("No medics, cannot perform testing!");
            alert.showAndWait();
        }
        else {
            // nad všetkými lekármi sa zavolá metóda work
            int testingTime = getSelectedItem().getTestingTime();
            for (Medic m: getMedics()) {
                testingTime = m.work(m, getSelectedItem(), testingTime);
            }
            // po cykle sa zavolá s vybranou vakcínou metóda test
            getSelectedItem().test(testingTime);
            // na záver sa zobrazí informačné okno
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("");
            alert.setHeaderText(null);
            alert.setContentText("Doing testing on" + getSelectedItem() + " for " + testingTime + " seconds.");
            alert.showAndWait();
            getSelectedItem().setTested(true);
            getSelectedItem().setProgress("2/3");
            // refresh tabuľky
            vaccineTableView.getColumns().get(0).setVisible(false);
            vaccineTableView.getColumns().get(0).setVisible(true);
            // pomocná funkcia pre nastavenie tlačidiel
            handleButtons();
        }
    }

    /***
     * tlačidlo pre začatie výroby vakcíny
     */
    public void startManufactureButtonPushed() {
        // v prípade, že nie sú pridaní žiadni biochemici, vyhodí sa výnimka
        if (ManufactureManager.getBiochemists().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("No biochemists, cannot perform manufacture!");
            alert.showAndWait();
        }
        else {
            // nad všetkými biochemikmi sa zavolá metóda work
            int manufactureTime = getSelectedItem().getManufactureTime();
            for (Biochemist b: ManufactureManager.getBiochemists()) {
                manufactureTime = b.work(b, getSelectedItem(), manufactureTime);
            }
            // po cykle sa zavolá s vybranou vakcínou metóda manufacture
            getSelectedItem().manufacture(manufactureTime);
            // na záver sa zobrazí informačné okno
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("");
            alert.setHeaderText(null);
            alert.setContentText("Manufacturing " + getSelectedItem() + " for " + manufactureTime + " seconds.");
            alert.showAndWait();
            getSelectedItem().setManufactured(true);
            getSelectedItem().setProgress("Done!");
            // refresh tabuľky
            vaccineTableView.getColumns().get(0).setVisible(false);
            vaccineTableView.getColumns().get(0).setVisible(true);
            // pomocná funkcia pre nastavenie tlačidiel
            handleButtons();
        }

    }

    /***
     * tlačidlo pre distribúciu vakcíny
     */
    public void distributeButtonPushed() {
        // zobrazí sa informačné okno
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("");
        alert.setHeaderText(null);
        // hlavný manažér vypočíta cenu vakcíny
        alert.setContentText("Vaccine " + getSelectedItem() + " was distributed for " + ((GeneralManager) StartScene.getManager()).calculatePrice(getSelectedItem()) + " Euros.");
        alert.showAndWait();
        distributeButton.setDisable(true);
        // vakcína je po distribúcií odstránená z tabuľky
        ObservableList<Vaccine> vaccines = vaccineTableView.getItems();
        vaccines.remove(getSelectedItem());
    }

    // Pomocné funkcie

    /***
     * funkcia blokuje alebo povoľuje tlačidlá ohľadom výroby pre jednotlivých manažérov a vakcíny
     */
    // Poradie procesu výroby: Výskum -> Testovanie -> Výroba -> Distribúcia
    // Hlavný manažér vie inicializovať ktorúkoľvek činnosť, ostatní iba svoju činnosť, avšak vždy musí byť dodržané poradie
    public void handleButtons() {
        // nastavenia pre hlavného manažéra
        if (getSelectedItem() != null  && StartScene.getManager() instanceof GeneralManager) {
            // vždy iba jedno tlačidlo je povolené podľa fázy výroby
            if (getSelectedItem().isResearched() && !(getSelectedItem().isTested()) && !(getSelectedItem().isManufactured())) {
                startResearchButton.setDisable(true);
                startTestingButton.setDisable(false);
                startManufactureButton.setDisable(true);
                distributeButton.setDisable(true);
            }
            else if (getSelectedItem().isTested() && getSelectedItem().isResearched() && !(getSelectedItem().isManufactured())) {
                startTestingButton.setDisable(true);
                startManufactureButton.setDisable(false);
                startResearchButton.setDisable(true);
                distributeButton.setDisable(true);
            }
            else if (getSelectedItem().isManufactured() && getSelectedItem().isResearched() && getSelectedItem().isTested()) {
                startManufactureButton.setDisable(true);
                startTestingButton.setDisable(true);
                startResearchButton.setDisable(true);
                distributeButton.setDisable(false);
            }
            else {
                startResearchButton.setDisable(false);
                startTestingButton.setDisable(true);
                startManufactureButton.setDisable(true);
                distributeButton.setDisable(true);
            }
        }
        // nastavenia pre ostatných manažérov
        // buď je povolené tlačidlo, na ktoré má oprávnenie daný manažér alebo nie je povolené žiadne tlačidlo
        else if (getSelectedItem() != null  && StartScene.getManager() instanceof ResearchManager) {
            startResearchButton.setDisable(getSelectedItem().isResearched());
        }
        else if (getSelectedItem() != null  && StartScene.getManager() instanceof TestingManager) {
            if (getSelectedItem().isResearched() && !(getSelectedItem().isTested())) {
                startTestingButton.setDisable(false);
            }
            else {
                startTestingButton.setDisable(true);
            }
        }
        else if (getSelectedItem() != null  && StartScene.getManager() instanceof ManufactureManager) {
            if (getSelectedItem().isResearched() && getSelectedItem().isTested() && !(getSelectedItem().isManufactured())) {
                startManufactureButton.setDisable(false);
            }
            else {
                startManufactureButton.setDisable(true);
            }
        }
    }

    /***
     * zoznam prvkov pre tabuľku
     * @return ObservableList vakcín
     */
    public ObservableList<Vaccine> getVaccines() {
        ObservableList<Vaccine> vaccines = FXCollections.observableArrayList();
        return vaccines;
    }

    /***
     * funkcia, ktorá pridá prvok do tabuľky a vytvorí inštanciu konkrétneho druhu vakcíny (Sputnik alebo Pfizer)
     */
    public void addNewVaccineToTableView() {
        if (vaccine.getText().equals("Sputnik")) {
            System.out.println("Sputnik was added.\n");
            Sputnik SputnikVaccine = new Sputnik(typeOfVaccine.getValue(), vaccine.getText(), Integer.parseInt(minimalAge.getText()), Integer.parseInt(price.getText()));
            vaccineTableView.getItems().add(SputnikVaccine);
        }
        else if (vaccine.getText().equals("Pfizer")) {
            System.out.println("Pfizer was added.\n");
            Pfizer PfizerVaccine = new Pfizer(typeOfVaccine.getValue(), vaccine.getText(), Integer.parseInt(minimalAge.getText()), Integer.parseInt(price.getText()));
            vaccineTableView.getItems().add(PfizerVaccine);
        }
    }

    /***
     * funkcia, ktorá skonzumuje všetky znaky okrem čísel (používa sa pri nastavení ceny a minimálneho veku vakcíny)
     * @param event
     */
    public void numbersOnly(KeyEvent event) {
        if (!event.getCharacter().matches("[0-9]")) {
            event.consume();
        }
    }

    /***
     * funkcia, pre zístenie označeného prvku v tabuľke
     * @return
     */
    public Vaccine getSelectedItem() {
        return vaccineTableView.getSelectionModel().getSelectedItem();
    }

    /***
     * funkcia, pre automatické nastavenie názvu vakcíny, podľa zvoleného typu
     */
    public void vaccineText() {
        if (StartScene.getManager() instanceof GeneralManager) {
            if (typeOfVaccine.getValue().equals("Vector Vaccine")) {
                vaccine.setText("Sputnik");
            } else if (typeOfVaccine.getValue().equals("RNA Vaccine")) {
                vaccine.setText("Pfizer");
            }
        }
    }

    /***
     * definícia serializácie vakcín v tabuľke
     */
    public void serialize() {
        try {
            FileOutputStream fileOut = new FileOutputStream("tableViewSerialization.txt");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            for(Vaccine v: vaccineTableView.getItems()) {
                out.writeObject(v);
            }
            out.close();
            fileOut.close();
            System.out.println("Serialization was successful.");
        }
        catch (IOException i) {
            i.printStackTrace();
        }
    }

    /***
     * definícia deserializácie vakcín v tabuľke
     * @throws IOException
     * @throws ClassNotFoundException
     */
    public void deserialize() throws IOException, ClassNotFoundException {
        FileInputStream fileInputStream = new FileInputStream("tableViewSerialization.txt");
        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
        while(true) {
            try {
                vaccineTableView.getItems().add((Vaccine) objectInputStream.readObject());
            } catch (EOFException e) {
                break;
            }
        }
        objectInputStream.close();
        fileInputStream.close();
    }
}