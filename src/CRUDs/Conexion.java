/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CRUDs;
import conexion.conexion;
import POJOs.CitaMedica;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author mayqm
 */
public class Conexion {
    


public class CrudCitaMedica {

    // Guardar
    public void guardar(CitaMedica c) {
        try {
            Connection con = Conexion.getConexion();
            String sql = "INSERT INTO citamedica(paciente, fecha, estado) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, c.getPaciente());
            ps.setString(2, c.getFecha());
            ps.setString(3, c.getEstado());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

   //////MODIf
    public void modificar(CitaMedica c) {
        try {
            Connection con = Conexion.getConexion();
            String sql = "UPDATE cita_medica SET paciente=?, fecha=?, estado=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
             ps.setString(1, c.getPaciente());
            ps.setString(2, c.getFecha());
            ps.setString(3, c.getEstado());
            ps.setInt(4, c.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

   //PARA ANULARRRRRRRR
    public void anular(int id) {
        try {
            Connection con = Conexion.getConexion();
            String sql = "UPDATE citamedica SET estado ANULADA";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

   // // PARA ELIMNAR
    public void eliminar(int id) {
        try {
            Connection con = Conexion.getConexion();
            String sql = "DELETE FROM citamedica";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    ////////////// Mostra
    public List<CitaMedica> listar() {
        List<CitaMedica> lista = new ArrayList<>();
        try {
            Connection con = Conexion.getConexion();
            String sql = "SELECT * FROM citamedica";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                CitaMedica c = new CitaMedica();
                c.setId(rs.getInt("id"));
                c.setPaciente(rs.getString(" paciente"));
                c.setFecha(rs.getString("fecha"));
                c.setEstado(rs.getString("estado"));
                lista.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}
}