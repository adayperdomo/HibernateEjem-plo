package com.aday.hibernateejemplo.modelo;

import javax.persistence.*;

@Entity
@Table(name="employee")
public class Empleado {

  // Atributos
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name="id")
  private long id;
  
  @Column(name="firstNane")
  private String nombre;
  
  @Column(name="salary")
  private double salario;
  
  @ManyToOne()
  @JoinColumn(name = "department", referencedColumnName = "id")
  private Departamento departamento;

  // Constructores
  public Empleado() {
  }

  public Empleado(long id, String nombre, double salario, Departamento departamento) {
    this.id = id;
    this.nombre = nombre;
    this.salario = salario;
    this.departamento = departamento;
  }

  // Getters setters
  public long getId() {
    return id;
  }

  public String getNombre() {
    return nombre;
  }

  public double getSalario() {
    return salario;
  }

  public Departamento getDepartamento() {
    return departamento;
  }

  public void setId(long id) {
    this.id = id;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public void setSalario(double salario) {
    this.salario = salario;
  }

  public void setDepartamento(Departamento departamento) {
    this.departamento = departamento;
  }

  // toString()

  @Override
  public String toString() {
    return "Empleado{" + "id=" + id + ", nombre=" + nombre + ", salario=" + salario + ", departamento=" + departamento + '}';
  }
  
}
