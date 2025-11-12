package com.aday.hibernateejemplo.modelo;

import javax.persistence.*;

@Entity
@Table(name="department")
public class Departamento {
  // Atributos
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name="id")
  private long id;
  
  @Column(name="deptName")
  private String nombre;

  // Constructores
  public Departamento() {
  }

  public Departamento(long id, String nombre) {
    this.id = id;
    this.nombre = nombre;
  }
  
  // Getters y setters

  public long getId() {
    return id;
  }

  public String getNombre() {
    return nombre;
  }

  public void setId(long id) {
    this.id = id;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }
  
  // toString()
  @Override
  public String toString() {
    return "Departamento{" + "id=" + id + ", nombre=" + nombre + '}';
  }
  
}
