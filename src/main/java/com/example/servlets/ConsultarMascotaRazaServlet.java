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

public class ConsultarMascotaRazaServlet extends HttpServlet {
    
    private MascotaDAO mascotaDAO;
    
    @Override
    public void init() throws ServletException {
        mascotaDAO = new MascotaDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        String raza = request.getParameter("raza");
        
        if (raza == null || raza.trim().isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().print("{\"error\":\"Parámetro raza requerido\"}");
            return;
        }
        
        try {
            List<Mascota> mascotas = mascotaDAO.consultarPorRaza(raza);
            
            // Crear Gson con adaptador para LocalDate
            Gson gson = new GsonBuilder()
                    .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
                    .create();
            String json = gson.toJson(mascotas);
            
            PrintWriter out = response.getWriter();
            out.print(json);
            out.flush();
            
        } catch (SQLException e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().print("{\"error\":\"Error al consultar mascotas\"}");
        }
    }
}

