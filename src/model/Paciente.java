package model;

import java.time.LocalDate;

public class Paciente {
     private int id_paciente;
     private String nombre;
     private String apellido;
     private String documento;
     private LocalDate fecha_nacimiento;
     private String telefono;
     private String direccion;
     private String eps;
     private String genero;

     //Constructor
     public Paciente(int id_paciente, String nombre, String apellido, String documento, LocalDate fecha_nacimiento, String telefono, String direccion, String eps, String genero){
         this.id_paciente=id_paciente;
         this.nombre=nombre;
         this.apellido=apellido;
         this.documento=documento;
         this.fecha_nacimiento=fecha_nacimiento;
         this.telefono=telefono;
         this.direccion=direccion;
         this.eps=eps;
         this.genero=genero;
     }

    public int getId_paciente() {
        return id_paciente;
    }

    public void setId_paciente(int id_paciente) {
        this.id_paciente = id_paciente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public LocalDate getFecha_nacimiento() {
        return fecha_nacimiento;
    }

    public void setFecha_nacimiento(LocalDate fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getEps() {
        return eps;
    }

    public void setEps(String eps) {
        this.eps = eps;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
}
