package app.gamestore.DAO;

import app.gamestore.config.Conexion;
import app.gamestore.modules.EGenero;
import app.gamestore.modules.EPlataforma;
import app.gamestore.modules.Games;
import javafx.collections.ObservableList;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GamesDAO {

    // Crear filas en sql
    public void create(Games game)throws IOException, SQLException {
        Connection conexion = Conexion.conectar();
        String dml = "INSERT INTO `game`(`codigo`,`titulo`,`precio`, `Stock`, `Disponible`, `codigo_egenero`, `codigo_eplataforma`)" +
                "VALUES (?, ?, ?, ?, ?,?,?)";
        PreparedStatement ps=conexion.prepareStatement(dml);
        ps.setString(1, game.getCodigo());
        ps.setString(2, game.getTitulo());
        ps.setInt(3, game.getPrecio());
        ps.setInt(4, game.getStock());
        ps.setBoolean(5, game.isDispo());
        ps.setInt(6, game.getGenero().getCodigo());
        ps.setInt(7, game.getPlataforma().getCodigo());

        ps.executeUpdate();
        conexion.close();
    }

    // Actualizar tabla
    public List<Games> update() throws IOException, SQLException{
        List<Games> lista=new ArrayList<>();
        String dml = "SELECT * FROM `game`";

        Connection conexion = Conexion.conectar();
        PreparedStatement ps=conexion.prepareStatement(dml);
        ResultSet rs = ps.executeQuery();

        while (rs.next()){
            EGenero genero = EGenero.values()[rs.getInt("codigo_egenero") - 1];
            EPlataforma plataforma = EPlataforma.values()[rs.getInt("codigo_eplataforma") - 1];

            lista.add(new Games(
                    rs.getString("titulo"),
                    rs.getString("codigo"),
                    rs.getInt("precio"),
                    rs.getInt("Stock"),
                    rs.getBoolean("Disponible"),
                    plataforma,
                    genero
            ));
        }
        conexion.close();
        return lista;
    }

    // Modificar filas
    public void updateDates(Games game) throws IOException, SQLException{
        Connection conexion = Conexion.conectar();
        String sql = "UPDATE `game` SET `titulo`= ?, `precio`= ?, `Stock`= ?, `Disponible`= ?, `codigo_egenero`= ?, `codigo_eplataforma`= ? WHERE `game`.`codigo` = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, game.getTitulo());
        ps.setInt(2, game.getPrecio());
        ps.setInt(3, game.getStock());
        ps.setBoolean(4, game.isDispo());
        ps.setInt(5, game.getGenero().getCodigo());
        ps.setInt(6, game.getPlataforma().getCodigo());
        ps.setString(7, game.getCodigo());

        ps.executeUpdate();
        conexion.close();
    }

    // Eliminar filas
    public void deleteData(String gameCode) throws IOException, SQLException{
        Connection conexion = Conexion.conectar();
        String sql = "DELETE FROM `game` WHERE codigo= ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1, gameCode);
        ps.executeUpdate();
        conexion.close();
    }

    // Encontrar fila gracias a un codigo en especifico
    public List<Games> findData(String gameCode)  throws IOException, SQLException{
        Connection conexion = Conexion.conectar();
        String sql = "SELECT * FROM `game` WHERE codigo = ?";
        PreparedStatement ps = conexion.prepareStatement(sql);
        ps.setString(1,gameCode);
        ResultSet rs = ps.executeQuery();
        List<Games> lista=new ArrayList<>();

        while(rs.next()){
            EGenero genero = EGenero.values()[rs.getInt("codigo_egenero") -1 ];
            EPlataforma plataforma = EPlataforma.values()[rs.getInt("codigo_eplataforma") -1];
            lista.add(new Games(
                    rs.getString("titulo"),
                    rs.getString("codigo"),
                    rs.getInt("precio"),
                    rs.getInt("Stock"),
                    rs.getBoolean("Disponible"),
                    plataforma,
                    genero
            ));
        }
        conexion.close();
        return lista;
    }
}
