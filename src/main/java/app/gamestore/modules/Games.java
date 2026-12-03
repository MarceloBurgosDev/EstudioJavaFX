package app.gamestore.modules;

import app.gamestore.DAO.GamesDAO;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class Games {
    private String titulo;
    private String codigo;
    private int precio;
    private int stock;
    private boolean dispo;
    private EPlataforma plataforma;
    private EGenero genero;

    public Games(String titulo, String codigo, int precio, int stock, boolean dispo, EPlataforma plataforma, EGenero genero) {
        this.titulo = titulo;
        this.codigo = codigo;
        this.precio = precio;
        this.stock = stock;
        this.dispo = dispo;
        this.plataforma = plataforma;
        this.genero = genero;
    }

    public Games() {}

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) throws IllegalArgumentException {
        if (precio > 0){
            this.precio = precio;
        }
        else {
            throw new IllegalArgumentException("El precio debe ser mayor a 0");
        }

    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public boolean isDispo() {
        return dispo;
    }

    public void setDispo(boolean dispo) {
        this.dispo = dispo;
    }

    public EPlataforma getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(EPlataforma plataforma) {
        this.plataforma = plataforma;
    }

    public EGenero getGenero() {
        return genero;
    }

    public void setGenero(EGenero genero) {
        this.genero = genero;
    }


    //READALL
    public List<Games> listar() throws IOException, SQLException {
        GamesDAO dao = new GamesDAO();
        return dao.update();
    }
    //READ QUERY
    public List<Games> listarQuery(String codigo) throws IOException, SQLException{
        GamesDAO dao = new GamesDAO();
        return dao.findData(codigo);
    }

    //UPDATE DATOS
    public void modificar(Games game) throws SQLException, IOException {
        GamesDAO dao = new GamesDAO();
        dao.updateDates(game);
    }
}
