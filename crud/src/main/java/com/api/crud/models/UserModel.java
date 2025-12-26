package com.api.crud.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/*Marca la clase como una entidad JPA, es decir, la tratara
* como una fila de una tabla en la BDD*/
@Entity
/*Indica el nombre que tendra la tabla en la base de datos*/
@Table(name = "user")
public class UserModel {

    //Marca el campo id como la clave primaria de la tabla
    @Id
    //Genera el id automaticamente cuando se inserta un usuario,
    // IDENTITY significa que se auto incrementa*/
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //clave primaria
    private Long id;

    //Datos del usuario
    private String nombre;
    private String apellido;
    private String numero;
    private String correo;
    private String direccion;

    //Constructor vacio
    public UserModel() {}

    //Constructor
    public UserModel(String apellido, String correo,
                     String direccion, Long id,
                     String nombre, String numero) {
        this.apellido = apellido;
        this.correo = correo;
        this.direccion = direccion;
        this.id = id;
        this.nombre = nombre;
        this.numero = numero;
    }


    //getters y setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}
