package app.gamestore.controller;

import app.gamestore.DAO.GamesDAO;
import app.gamestore.modules.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class HelloController {
    @FXML private Button btnCargar;
    @FXML private Button btnActualizar;
    @FXML private Button btnLimpiar;
    @FXML private CheckBox checkDispo;
    //Table 1
    @FXML private TableColumn<Games, String> colCodigo;
    @FXML private TableColumn<Games, String> colDispo;
    @FXML private TableColumn<Games, EGenero> colGenero;
    @FXML private TableColumn<Games, EPlataforma> colPlataforma;
    @FXML private TableColumn<Games, Integer> colPrecio;
    @FXML private TableColumn<Games, Integer> colStock;
    @FXML private TableColumn<Games, String> colTitulo;
    @FXML private TableView<Games> tableView;

    //Tabla 2: Recibe datos tras busqueda por codigo en base de datos.
    @FXML private TableView<Games> tableView2;
    @FXML private TableColumn<Games, String> colCodigo2;
    @FXML private TableColumn<Games, String> colDispo2;
    @FXML private TableColumn<Games, EGenero> colGenero2;
    @FXML private TableColumn<Games, EPlataforma> colPlataforma2;
    @FXML private TableColumn<Games, Integer> colPrecio2;
    @FXML private TableColumn<Games, Integer> colStock2;
    @FXML private TableColumn<Games, String> colTitulo2;

    @FXML private ComboBox<EGenero> comboGenero;
    @FXML private ComboBox<EPlataforma> comboPlataforma;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtStock;
    @FXML private TextField txtTitulo;



    public ObservableList<Games> listaJuegos;
    public ObservableList<Games> listaConsulta;
    Games game = new Games();



    @FXML public void initialize() throws SQLException, IOException {

        // enums para combo-box
        comboGenero.getItems().setAll(EGenero.values());
        comboPlataforma.getItems().setAll(EPlataforma.values());

        //Columnas tabla 1
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        colDispo.setCellValueFactory(new PropertyValueFactory<>("dispo"));
        colGenero.setCellValueFactory(new PropertyValueFactory<>("genero"));
        colPlataforma.setCellValueFactory(new PropertyValueFactory<>("plataforma"));

        //Columnas tabla 2
        colTitulo2.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colCodigo2.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colPrecio2.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colStock2.setCellValueFactory(new PropertyValueFactory<>("stock"));
        colDispo2.setCellValueFactory(new PropertyValueFactory<>("dispo"));
        colGenero2.setCellValueFactory(new PropertyValueFactory<>("genero"));
        colPlataforma2.setCellValueFactory(new PropertyValueFactory<>("plataforma"));

        // Creacion de ObservableList
        listaJuegos = FXCollections.observableArrayList();
        listaConsulta = FXCollections.observableArrayList();

        // Enlace unico: Lo que hace este codigo es decirle a las tablas de donde sacar la informacion.
        tableView.setItems(listaJuegos);
        tableView2.setItems(listaConsulta);

        // Al ser un observable list, posee la funcion setAll que reemplaza todo lo que tenga en su interior, con lo que
        // retorna del objeto game.listar();
        listaJuegos.setAll(game.listar());  // Carga todos los datos que estan en base de datos
    }

    // Metodo agregar a la base de datos y tabla
    public void agregar() throws SQLException, IOException {
        // Obtencion de datos
        String codigo = txtCodigo.getText();
        String titulo = txtTitulo.getText();
        String precio = txtPrecio.getText();
        String stock = txtStock.getText();
        boolean dispo = checkDispo.isSelected();
        EGenero genero = comboGenero.getValue();
        EPlataforma plataforma = comboPlataforma.getValue();
        GamesDAO gDAO = new GamesDAO();

        try{
            Games nuevo = new Games(titulo, codigo, Integer.parseInt(precio), Integer.parseInt(stock), dispo, plataforma, genero);
            gDAO.create(nuevo); // Metodo en DAO que permite almacenar en base de datos (SQL EJECUCION)
            listaJuegos.setAll(game.listar()); // Se reemplaza la lista original con una consulta (se actualiza la tabla)
            alert(Alert.AlertType.INFORMATION, "EXITO", "EXITO");
            limpiar();
        } catch (NumberFormatException e) {
            alert(Alert.AlertType.ERROR, "Precio y stock deben ser números enteros", "ERROR");
        } catch (IllegalArgumentException | SQLException | IOException e) {
            alert(Alert.AlertType.ERROR, e.getMessage(), "ERROR");
        }
    }
    // Modificacion de datos, se le debe indicar el codigo en la app para modificar
    public void modificar() throws SQLException, IOException {
        // Obtencion de datos
        String codigo = txtCodigo.getText();
        String titulo = txtTitulo.getText();
        String precio = txtPrecio.getText();
        String stock = txtStock.getText();
        boolean dispo = checkDispo.isSelected();
        EGenero genero = comboGenero.getValue();
        EPlataforma plataforma = comboPlataforma.getValue();
        try{
            Games gameMOD = new Games(titulo, codigo, Integer.parseInt(precio), Integer.parseInt(stock), dispo,plataforma, genero);
            game.modificar(gameMOD); // EJECUCION SQL
            listaJuegos.setAll(game.listar()); // Se reemplaza la lista original con una consulta (se actualiza la tabla)
            alert(Alert.AlertType.INFORMATION, "EXITO", "MODIFICACION EXITOSA");
        }
        catch (NumberFormatException e) {
            alert(Alert.AlertType.ERROR, "Precio y stock deben ser números enteros", "ERROR");
        } catch (IllegalArgumentException e) {
            alert(Alert.AlertType.ERROR, e.getMessage(), "ERROR");
        }
    }

    public void deleteData() throws SQLException, IOException {
        // Aca me falta colocar un try y un except, pero ya me dio flojera

        String codigo = txtCodigo.getText();
        for (Games list : listaJuegos){ // Es equivalente a un foreach en python, recorre la lista y el objeto se alamacena en 'list'
            if(list.getCodigo().equals(codigo)){
                GamesDAO dao = new GamesDAO();
                dao.deleteData(codigo); // EJECUCION SQL
                listaJuegos.setAll(game.listar());  // Se reemplaza la lista original con una consulta (se actualiza la tabla)
                alert(Alert.AlertType.INFORMATION, "EXITO", "ELIMINIACION EXITOSA");
                return;
            }
        }
        alert(Alert.AlertType.ERROR, "No codigo ingresado no encontrado!!", "Error, no existe");
    }


    public void find(){
        String codigo = txtCodigo.getText();
        if (codigo.isEmpty() || codigo == null){
            alert(Alert.AlertType.ERROR, "Debes ingresar un codigo valido para realizar la busqueda", "ERROR");
        }
        else {
            try {
                // Si se fijan le setie la informacion solamente aca, lo hice porque cuando se realice la busqueda especifica por codigo, ahi recien se muestren datos
                listaConsulta.setAll(game.listarQuery(codigo));  // Se reemplaza la lista original con una consulta (se actualiza la tabla)
                limpiar();
            } catch (SQLException | IOException e) {
                alert(Alert.AlertType.ERROR, e.getMessage(), "ERROR");
            }
        }
    }

    public void alert(Alert.AlertType type, String mensaeje,String titulo){
        Alert alrt = new Alert(type);
        alrt.setContentText(mensaeje);
        alrt.setTitle(titulo);
        alrt.showAndWait();
    }

    public void limpiar(){
        txtCodigo.clear();
        txtStock.clear();
        txtTitulo.clear();
        txtPrecio.clear();
    }
}


