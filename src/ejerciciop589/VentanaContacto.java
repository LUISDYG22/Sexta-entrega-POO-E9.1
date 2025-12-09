package ejerciciop589;
/**
 *
 * @author Luis Daniel Yepez G
 */
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class VentanaContacto extends Application {

    private ListaContactos listaContactos = new ListaContactos();
    
    private TextField txtNombres, txtApellidos, txtDireccion, txtTelefono, txtCorreo;
    private DatePicker pickerFecha;
    private ListView<Contacto> listViewContactos;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Ejercicio 9.1 - Contactos");

        GridPane grid = new GridPane();
        grid.setHgap(10); 
        grid.setVgap(10); 
        grid.setPadding(new Insets(10, 10, 10, 10));

        grid.add(new Label("Nombres:"), 0, 0);
        txtNombres = new TextField();
        grid.add(txtNombres, 1, 0);

        grid.add(new Label("Apellidos:"), 0, 1);
        txtApellidos = new TextField();
        grid.add(txtApellidos, 1, 1);
        
        grid.add(new Label("Fecha Nacimiento:"), 0, 2);
        pickerFecha = new DatePicker(); // Calendario
        grid.add(pickerFecha, 1, 2);

        grid.add(new Label("Dirección:"), 0, 3);
        txtDireccion = new TextField();
        grid.add(txtDireccion, 1, 3);
        
        grid.add(new Label("Teléfono:"), 0, 4);
        txtTelefono = new TextField();
        grid.add(txtTelefono, 1, 4);
        
        grid.add(new Label("Correo:"), 0, 5);
        txtCorreo = new TextField();
        grid.add(txtCorreo, 1, 5);

        Button btnGuardar = new Button("Guardar");
        grid.add(btnGuardar, 1, 6);

        listViewContactos = new ListView<>();
        listViewContactos.setPrefHeight(150);
        
        VBox root = new VBox(10); 
        root.setPadding(new Insets(10));
        root.getChildren().addAll(grid, new Label("Lista de Contactos:"), listViewContactos);

        btnGuardar.setOnAction(e -> guardarContacto());

        Scene scene = new Scene(root, 400, 500);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void guardarContacto() {
        try {
            if (pickerFecha.getValue() == null) {
                mostrarAlerta("Error", "Selecciona una fecha por favor.");
                return;
            }
            
            Contacto nuevo = new Contacto(
                txtNombres.getText(), 
                txtApellidos.getText(), 
                pickerFecha.getValue(), 
                txtDireccion.getText(), 
                txtTelefono.getText(), 
                txtCorreo.getText()
            );

            listaContactos.agregarContacto(nuevo);
            
            listViewContactos.getItems().add(nuevo);
            
            txtNombres.clear();
            txtApellidos.clear();
            pickerFecha.setValue(null);
            txtDireccion.clear();
            txtTelefono.clear();
            txtCorreo.clear();
            
        } catch (Exception ex) {
            mostrarAlerta("Error", "Algo salió mal: " + ex.getMessage());
        }
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
