package com.example.servlets;

import com.example.dao.MascotaDAO;
import com.example.model.Mascota;
import com.example.util.LocalDateAdapter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class ListarMascotasServlet extends HttpServlet {
    
    private MascotaDAO mascotaDAO;
    
    @Override
    public void init() throws ServletException {
        mascotaDAO = new MascotaDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        System.out.println("ListarMascotasServlet: Petición recibida");
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.setHeader("Access-Control-Allow-Origin", "*");
        
        try {
            System.out.println("ListarMascotasServlet: Obteniendo mascotas de la BD");
            List<Mascota> mascotas = mascotaDAO.listarMascotas();
            System.out.println("ListarMascotasServlet: Se encontraron " + mascotas.size() + " mascotas");
            
            // Crear Gson con adaptador para LocalDate
            Gson gson = new GsonBuilder()
                    .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
                    .create();
            String json = gson.toJson(mascotas);
            
            PrintWriter out = response.getWriter();
            out.print(json);
            out.flush();
            
            System.out.println("ListarMascotasServlet: Respuesta enviada correctamente");
            
        } catch (SQLException e) {
            System.err.println("ListarMascotasServlet: Error SQL: " + e.getMessage());
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.setContentType("application/json");
            response.getWriter().print("{\"error\":\"Error al listar mascotas: " + e.getMessage() + "\"}");
        } catch (Exception e) {
            System.err.println("ListarMascotasServlet: Error general: " + e.getMessage());
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.setContentType("application/json");
            response.getWriter().print("{\"error\":\"Error al listar mascotas: " + e.getMessage() + "\"}");
        }
    }
}

