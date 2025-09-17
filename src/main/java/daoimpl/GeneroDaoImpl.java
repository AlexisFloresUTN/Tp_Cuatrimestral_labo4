package daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.IGeneroDao;
import entidades.Genero;
import excepciones.DataAccessException;
import util.AdministradorDeConexiones;

public class GeneroDaoImpl implements IGeneroDao {

    private static final String OBTENER_GENERO_POR_ID = "SELECT ID_Genero, Descripcion FROM Generos WHERE ID_Genero = ?";
   private static final  String LEER_TODO = "SELECT ID_Genero, Descripcion FROM Generos";

    @Override
    public Genero obtenerGeneroPorId(int id) {
        Genero genero = null;
        try (Connection conn = AdministradorDeConexiones.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(OBTENER_GENERO_POR_ID)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    genero = new Genero();
                    genero.setId(rs.getInt("ID_Genero"));
                    genero.setDescripcion(rs.getString("Descripcion"));
                }
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error al obtener género con ID " + id, e);
        }
        return genero;
    }


    @Override
    public List<Genero> readAll() {
        List<Genero> generos = new ArrayList<>();

        try (Connection conn = AdministradorDeConexiones.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(LEER_TODO);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Genero genero = new Genero();
                genero.setId(rs.getInt("ID_Genero"));
                genero.setDescripcion(rs.getString("Descripcion"));
                generos.add(genero);
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error al leer todos los géneros.", e);
        }

        return generos;
    }



}

