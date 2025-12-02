package com.example.servlets;

import com.example.dao.MascotaDAO;
import com.example.model.Mascota;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;

public class RegistroMascotaServlet extends HttpServlet {
    
    private MascotaDAO mascotaDAO;
    
    @Override
    public void init() throws ServletException {
        mascotaDAO = new MascotaDAO();
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        System.out.println("========================================");
        System.out.println("RegistroMascotaServlet: Petición POST recibida");
        System.out.println("Context Path: " + request.getContextPath());
        System.out.println("Request URI: " + request.getRequestURI());
        
        try {
            // Obtener parámetros del formulario
            String nombre = request.getParameter("name");
            String tipo = request.getParameter("tipo");
            String raza = request.getParameter("raza_perro");
            if (raza == null || raza.isEmpty() || raza.trim().isEmpty()) {
                raza = request.getParameter("raza_gato");
            }
            if (raza == null || raza.isEmpty() || raza.trim().isEmpty()) {
                raza = "Otro";
            }
            String genero = request.getParameter("genero");
            String edadStr = request.getParameter("edad");
            boolean vacunado = "On".equals(request.getParameter("vacunas"));
            String precioStr = request.getParameter("precio");
            
            System.out.println("Parámetros recibidos:");
            System.out.println("  - nombre: " + nombre);
            System.out.println("  - tipo: " + tipo);
            System.out.println("  - raza: " + raza);
            System.out.println("  - genero: " + genero);
            System.out.println("  - edad: " + edadStr);
            System.out.println("  - vacunado: " + vacunado);
            System.out.println("  - precio: " + precioStr);
            
            // Validar parámetros requeridos
            if (nombre == null || nombre.trim().isEmpty()) {
                System.out.println("ERROR: Nombre vacío");
                response.sendRedirect(request.getContextPath() + "/Registro.html?error=campos_vacios");
                return;
            }
            
            // Convertir tipo y género
            tipo = "0".equals(tipo) ? "Perro" : "Gato";
            genero = "0".equals(genero) ? "Masculino" : "Femenino";
            
            // Validar y convertir edad
            int edad = 0;
            if (edadStr != null && !edadStr.trim().isEmpty()) {
                try {
                    edad = Integer.parseInt(edadStr);
                } catch (NumberFormatException e) {
                    edad = 0;
                }
            }
            
            // Si no se proporciona precio, usar un valor por defecto
            BigDecimal precio = new BigDecimal("100000");
            if (precioStr != null && !precioStr.trim().isEmpty()) {
                try {
                    precio = new BigDecimal(precioStr);
                } catch (NumberFormatException e) {
                    precio = new BigDecimal("100000");
                }
            }
            
            // Crear objeto Mascota
            Mascota mascota = new Mascota(nombre.trim(), tipo, raza.trim(), genero, edad, vacunado, precio);
            mascota.setImagen("images/default-image.jpg");
            
            // Guardar en base de datos
            System.out.println("Guardando mascota en la BD...");
            int idMascota = mascotaDAO.crearMascota(mascota);
            System.out.println("ID de mascota creada: " + idMascota);
            
            if (idMascota > 0) {
                System.out.println("Mascota registrada exitosamente. Redirigiendo...");
                // Redirigir a página de éxito o listado
                response.sendRedirect(request.getContextPath() + "/Ventas.html?success=true&id=" + idMascota);
            } else {
                System.out.println("ERROR: No se pudo crear la mascota (idMascota = 0)");
                response.sendRedirect(request.getContextPath() + "/Registro.html?error=error_guardar");
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("ERROR SQL al registrar mascota: " + e.getMessage());
            System.err.println("Stack trace completo:");
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/Registro.html?error=error_bd");
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("ERROR GENERAL al registrar mascota: " + e.getMessage());
            System.err.println("Stack trace completo:");
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/Registro.html?error=error_general");
        }
        System.out.println("========================================");
    }
}

