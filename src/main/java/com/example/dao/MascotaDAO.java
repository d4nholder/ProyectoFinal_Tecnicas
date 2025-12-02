package com.example.dao;

import com.example.model.Mascota;
import com.example.util.ConexionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MascotaDAO {
    
    public int crearMascota(Mascota mascota) throws SQLException {
        String sql = "INSERT INTO mascotas (nombre, tipo, raza, genero, edad, vacunado, estado, precio, fecha_registro, imagen) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = ConexionDB.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, mascota.getNombre());
            stmt.setString(2, mascota.getTipo());
            stmt.setString(3, mascota.getRaza());
            stmt.setString(4, mascota.getGenero());
            stmt.setInt(5, mascota.getEdad());
            stmt.setBoolean(6, mascota.isVacunado());
            stmt.setString(7, mascota.getEstado());
            stmt.setBigDecimal(8, mascota.getPrecio());
            stmt.setDate(9, Date.valueOf(mascota.getFechaRegistro()));
            stmt.setString(10, mascota.getImagen());
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }
            return 0;
        }
    }
    
    public List<Mascota> listarMascotas() throws SQLException {
        String sql = "SELECT * FROM mascotas ORDER BY fecha_registro DESC";
        List<Mascota> mascotas = new ArrayList<>();
        
        try (Connection conn = ConexionDB.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                mascotas.add(mapResultSetToMascota(rs));
            }
        }
        return mascotas;
    }
    
    public List<Mascota> consultarPorRaza(String raza) throws SQLException {
        String sql = "SELECT * FROM mascotas WHERE raza LIKE ? AND estado = 'DISPONIBLE' ORDER BY fecha_registro DESC";
        List<Mascota> mascotas = new ArrayList<>();
        
        try (Connection conn = ConexionDB.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, "%" + raza + "%");
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    mascotas.add(mapResultSetToMascota(rs));
                }
            }
        }
        return mascotas;
    }
    
    public Mascota obtenerPorId(int id) throws SQLException {
        String sql = "SELECT * FROM mascotas WHERE id = ?";
        
        try (Connection conn = ConexionDB.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToMascota(rs);
                }
            }
        }
        return null;
    }
    
    public boolean actualizarEstado(int id, String estado) throws SQLException {
        String sql = "UPDATE mascotas SET estado = ? WHERE id = ?";
        
        try (Connection conn = ConexionDB.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, estado);
            stmt.setInt(2, id);
            
            return stmt.executeUpdate() > 0;
        }
    }
    
    private Mascota mapResultSetToMascota(ResultSet rs) throws SQLException {
        Mascota mascota = new Mascota();
        mascota.setId(rs.getInt("id"));
        mascota.setNombre(rs.getString("nombre"));
        mascota.setTipo(rs.getString("tipo"));
        mascota.setRaza(rs.getString("raza"));
        mascota.setGenero(rs.getString("genero"));
        mascota.setEdad(rs.getInt("edad"));
        mascota.setVacunado(rs.getBoolean("vacunado"));
        mascota.setEstado(rs.getString("estado"));
        mascota.setPrecio(rs.getBigDecimal("precio"));
        Date fechaRegistro = rs.getDate("fecha_registro");
        if (fechaRegistro != null) {
            mascota.setFechaRegistro(fechaRegistro.toLocalDate());
        }
        mascota.setImagen(rs.getString("imagen"));
        return mascota;
    }
}

