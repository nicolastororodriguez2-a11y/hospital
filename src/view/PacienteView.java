package view;

import connection.Conexion;
import controller.PacientesController;
import model.Paciente;

import javax.swing.*;
import java.sql.Connection;
import java.util.ArrayList;
import java.time.LocalDate;

public class PacienteView {

    PacientesController pacientesController = new PacientesController();
    Conexion conexion = new Conexion();

    public  void Mostrar(){
        ArrayList<Paciente> ListaPaciente = new ArrayList<>();
        ListaPaciente=pacientesController.Mostrar();
        for (Paciente paciente:ListaPaciente){
            System.out.println("ID: "+paciente.getId_paciente());
            System.out.println("Nombre: "+paciente.getNombre());
            System.out.println("Apellido: "+paciente.getApellido());
            System.out.println("Documento: "+paciente.getDocumento());
            System.out.println("Fecha de nacimiento: "+paciente.getFecha_nacimiento());
            System.out.println("Telefono: "+paciente.getTelefono());
            System.out.println("Direccion: "+paciente.getDireccion());
            System.out.println("Eps: "+paciente.getEps());
            System.out.println("Genero: "+paciente.getGenero());
            System.out.println("-------------------------------------------");
        }
    }
    public void Agregar(){
        String nombre= JOptionPane.showInputDialog("Ingresa el nombre ");
        String apellido= JOptionPane.showInputDialog("Ingresa el apellido ");
        String documento= JOptionPane.showInputDialog("Ingresa el documento ");
        LocalDate fecha_nacimiento = LocalDate.parse(JOptionPane.showInputDialog("Ingresa la fecha de nacimiento (AAAA-MM-DD)"));
        String telefono= JOptionPane.showInputDialog("Ingresa el telefono ");
        String direccion= JOptionPane.showInputDialog("Ingresa direccion ");
        String eps= JOptionPane.showInputDialog("Ingresa la EPS ");
        String genero= JOptionPane.showInputDialog("Ingresa el genero: ");

        Paciente paciente = new Paciente(0,nombre,apellido,documento,fecha_nacimiento,telefono,direccion,eps,genero);
        pacientesController.agregar(paciente);
    }
    public void Eliminar(){
        int id=Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ID del paciente que desea eliminar "));
        pacientesController.eliminar(id);
    }
    public void Actualizar(){
        int id= Integer.parseInt(JOptionPane.showInputDialog("Ingresa el ID del paciente que dea actualizar "));
        String nombre= JOptionPane.showInputDialog("Ingresa el nombre ");
        String apellido= JOptionPane.showInputDialog("Ingresa el apellido ");
        String documento= JOptionPane.showInputDialog("Ingresa el documento ");
        LocalDate fecha_nacimiento = LocalDate.parse(JOptionPane.showInputDialog("Ingresa la fecha de nacimiento (AAAA-MM-DD)"));
        String telefono= JOptionPane.showInputDialog("Ingresa el telefono ");
        String direccion= JOptionPane.showInputDialog("Ingresa direccion ");
        String eps= JOptionPane.showInputDialog("Ingresa la EPS ");
        String genero= JOptionPane.showInputDialog("Ingresa el genero: ");

        Paciente paciente = new Paciente(id,nombre,apellido,documento,fecha_nacimiento,telefono,direccion,eps,genero);
        pacientesController.editar(paciente);
    }
    public void menu(){
        int op=Integer.parseInt(JOptionPane.showInputDialog("1. Mostrar \n2. Agregar \n3. Actualizar \n4. Eliminiar \n5. Salir \nIngresa una opcion "));
        switch (op){
            case 1:
                Mostrar();
                break;
            case 2:
                Agregar();
                break;
            case 3:
                Actualizar();
                break;
            case 4:
                Eliminar();
                break;
            case 5:
                System.exit(0);
                break;
            default:
                JOptionPane.showMessageDialog(null,"Opcion incorrecta");
        }
        menu();
    }

    static void main(){
        PacienteView pacienteView = new PacienteView();
        pacienteView.menu();
    }
}
