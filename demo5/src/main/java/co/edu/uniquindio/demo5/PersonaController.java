package co.edu.uniquindio.demo5;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class PersonaController {

    @FXML
    private Button btnGuardar;

    @FXML
    private Button btnVerDatos;

    @FXML
    private TableColumn<Persona, String> colName;

    @FXML
    private TableColumn<Persona, String> colSex;

    @FXML
    private TableColumn<Persona, String> colCity;


    @FXML
    private TableView<Persona> tablePerson;


    @FXML
    private TextField txtName;

    @FXML
    private TextField txtSex;

    @FXML
    private TextField txtCity;


    private ObservableList<Persona> listaPersonas = FXCollections.observableArrayList();

    private ObservableList<Persona> listaVisible = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        colName.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getName()));
        colSex.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getSex()));
        colCity.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getCity()));
        tablePerson.setItems(listaVisible);
    }

    @FXML
    private void guardar() {
        String nombre = txtName.getText();
        String sexo = txtSex.getText();
        String ciudad = txtCity.getText();


        if (!nombre.isEmpty() && !sexo.isEmpty() && !ciudad.isEmpty()) {
            Persona p = new Persona(nombre, ciudad, sexo);
            listaPersonas.add(p);

            txtName.clear();
            txtSex.clear();
            txtCity.clear();
        }
    }

    @FXML
    private void verdatos() {

        listaVisible.setAll(listaPersonas);

    }
}
