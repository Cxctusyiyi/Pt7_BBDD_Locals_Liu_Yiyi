package com.example.pt7_bbdd_locals_liu_yiyi;

public class Conductor {

    int id;
    String nombre;
    String apellido;
    String marca;
    String modelo;
    String matricula;

    public Conductor(){}
    public Conductor(int id, String nombre, String apellido, String marca, String modelo, String matricula) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.marca = marca;
        this.modelo = modelo;
        this.matricula = matricula;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getMatricula() {
        return matricula;
    }


    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
