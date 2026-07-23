package controller;
import model.Paciente;
import connection.Conexion;

import javax.swing.*;
import java.sql.Connection;
import java.sql.JDBCType;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.Date;

public class PacientesController {

    Conexion conexion = new Conexion();

    // metodo agregar
    public void agregar(Paciente paciente){
        Connection con = conexion.getConexion();

        String query = "INSERT INTO paciente(nombre,apellido,documento,fecha_nacimiento,telefono,direccion,eps,genero) VALUES (?,?,?,?,?,?,?,?)";

        try {
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, paciente.getNombre());
            pst.setString(2, paciente.getApellido());
            pst.setString(3,paciente.getDocumento());
            pst.setDate(4,java.sql.Date.valueOf(paciente.getFecha_nacimiento()));
            pst.setString(5, paciente.getTelefono());
            pst.setString(6, paciente.getDireccion());
            pst.setString(7, paciente.getEps());
            pst.setString(8, paciente.getGenero());

            int resutado = pst.executeUpdate();
            if (resutado>0){
                JOptionPane.showMessageDialog(null,"Paciente agregado correctamente");
            }
            else {
                JOptionPane.showMessageDialog(null,"Error al agregar paciente");
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
    //Eliminar
    public void eliminar(int id){
        Connection con = conexion.getConexion();

        String query="DELET FROM paciente WHERE id_paciente = ?";

        try {
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1,id);

            int resutado = pst.executeUpdate();
            if (resutado>0){
                JOptionPane.showMessageDialog(null,"Paciente se elimino correctamente");
            }
            else {
                JOptionPane.showMessageDialog(null,"Error al eliminar paciente");
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
    public void editar(Paciente paciente) {
        Connection con = conexion.getConexion();

        String query = "UPDATE paciente SET nombre=?,apellido=?,documento=?,fecha_nacimiento=?,telefono=?,direccion=?,eps=?,genero=? WHERE id_paciente=?";

        try {
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, paciente.getNombre());
            pst.setString(2, paciente.getApellido());
            pst.setString(3, paciente.getDocumento());
            pst.setDate(4, java.sql.Date.valueOf(paciente.getFecha_nacimiento()));
            pst.setString(5, paciente.getTelefono());
            pst.setString(6, paciente.getDireccion());
            pst.setString(7, paciente.getEps());
            pst.setString(8, paciente.getGenero());

            pst.setInt(9, paciente.getId_paciente());

            int resutado = pst.executeUpdate();
            if (resutado > 0) {
                JOptionPane.showMessageDialog(null, "Paciente actualizado correctamente");
            } else {
                JOptionPane.showMessageDialog(null, "Error al actualizar paciente");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public ArrayList<Paciente> Mostrar(){

        ArrayList<Paciente> ListaPaciente = new ArrayList<>();

        Connection con= conexion.getConexion();

        String query = "SELECT * FROM paciente";

        try {

            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs=pst.executeQuery();



            while(rs.next()){
                Paciente paciente = new Paciente(
                        rs.getInt("id_paciente"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("documento"),
                        rs.getDate("fecha_nacimiento").toLocalDate(),
                        rs.getString("telefono"),
                        rs.getString("direccion"),
                        rs.getString("eps"),
                        rs.getString("genero")
                );
                ListaPaciente.add(paciente);

            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return  ListaPaciente;

    }
}
