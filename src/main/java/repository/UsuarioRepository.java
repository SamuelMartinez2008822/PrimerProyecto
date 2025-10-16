package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Usuario;

public class UsuarioRepository {
    /** Insertar usuario a la base de datos */
    public static void insertarUsuario(Usuario usuario) {
        /* Sentencia SQL */
        String sql = "INSERT INTO usuario (nombre, edad) VALUES (?, ?)";

        try (Connection conn = Conexion.getConnection()) {
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setString(1, usuario.getNombre());
            preparedStatement.setLong(2, usuario.getEdad());
            preparedStatement.execute();
            System.out.println("Usuario insertado correctamente");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Usuario> listarUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuario";

        try (Connection connection = Conexion.getConnection()) {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                usuarios.add(new Usuario(
                        resultSet.getInt("id"),
                        resultSet.getString("nombre"),
                        resultSet.getLong("edad")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return usuarios;
    }

    public Usuario buscarUsuarioNombre(String nombre) {
        Usuario usuario = null;
        String sql = "SELECT * FROM USUARIO WHERE NOMBRE = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,nombre);
            ResultSet resultSet = preparedStatement.executeQuery();

            if(resultSet.next()) {
                return new Usuario(
                    resultSet.getInt("id"),
                    resultSet.getString("nombre"),
                    resultSet.getLong("edad"));
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return usuario;
    }

    public boolean eliminarUsuarioId(int id) {
        String sql = "DELETE FROM USUARIO WHERE ID = ?";
    
        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            int filasAfectadas = preparedStatement.executeUpdate();

            return filasAfectadas > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean editarUsuario(int id, String nuevoNombre, Long nuevaEdad) {
        String sql = "UPDATE usuario SET nombre = ?, edad = ? WHERE id = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, nuevoNombre);
            preparedStatement.setLong(2, nuevaEdad);
            preparedStatement.setInt(3, id);

            int filasAfectadas = preparedStatement.executeUpdate();
            return filasAfectadas > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}