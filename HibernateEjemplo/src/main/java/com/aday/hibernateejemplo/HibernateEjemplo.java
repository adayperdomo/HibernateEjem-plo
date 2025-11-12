package com.aday.hibernateejemplo;

import com.aday.hibernateejemplo.modelo.Departamento;
import com.aday.hibernateejemplo.modelo.Empleado;
import java.util.List;
import org.hibernate.query.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class HibernateEjemplo {

  public static void main(String[] args) {
    System.out.println("Iniciando aplicación de Hibernate...");

    //leerDepartamentos();
    //crearDepartamentoEmpleado();
    //leerDepartamentos();
    //leerEmpleados();
    //actualizarSalario(9, 10000);
    eliminarEmpleado(9);
    eliminarDepartamento(1);
  }

  public static void leerDepartamentos() {
    Session session = null;
    try {
      session = HibernateUtil.getSessionFactory().openSession();

      //Operación CRUD.
      Query<Departamento> query = session.createQuery("FROM Departamento", Departamento.class);
      List<Departamento> departamentos = query.list();

      System.out.println("Lista de departamentos:");
      for (Departamento dept : departamentos) {
        System.out.println(dept);
      }

    } catch (Exception e) {
      System.err.println("Error al leer los departamentos: " + e.getMessage());
    } finally {
      if (session != null && session.isOpen()) {
        session.close();
      }
    }
  }

  public static void leerEmpleados() {
    Session session = null;
    try {
      session = HibernateUtil.getSessionFactory().openSession();

      //Operación CRUD.
      Query<Empleado> query = session.createQuery("FROM Empleado", Empleado.class);
      List<Empleado> empleados = query.list();

      System.out.println("Lista de empleados:");
      for (Empleado emp : empleados) {
        System.out.println(emp);
      }

    } catch (Exception e) {
      System.err.println("Error al leer los empleados: " + e.getMessage());
    } finally {
      if (session != null && session.isOpen()) {
        session.close();
      }
    }
  }

  public static void crearDepartamentoEmpleado() {
    Session session = null;
    Transaction tx = null;
    try {
      session = HibernateUtil.getSessionFactory().openSession();

      //Operación CRUD.
      tx = session.beginTransaction();

      Departamento departamento = new Departamento();
      departamento.setNombre("Management");
      session.save(departamento);

      Empleado empleado = new Empleado();
      empleado.setNombre("Aday");
      empleado.setSalario(8000);
      empleado.setDepartamento(departamento);
      session.save(empleado);

      tx.commit();
      System.out.println("Objeto insertados correctamente: ");
      System.out.println("Departamento: " + departamento);
      System.out.println("Empleado: " + empleado);

    } catch (Exception e) {
      System.err.println("Error al insertar departamento y empleado: " + e.getMessage());
      if (tx != null) {
        tx.rollback();
      }
    } finally {
      if (session != null && session.isOpen()) {
        session.close();
      }
    }
  }

  public static void actualizarSalario(long id, double nuevoSalario) {
    Session session = null;
    Transaction tx = null;
    try {
      session = HibernateUtil.getSessionFactory().openSession();

      //Operación CRUD.
      tx = session.beginTransaction();

      Empleado empleado = session.get(Empleado.class, id);

      if (empleado != null) {
        double salarioAnterior = empleado.getSalario();
        empleado.setSalario(nuevoSalario);
        session.update(empleado);
        tx.commit();
        System.out.println("Salario actualizado para el empleado " + empleado.getNombre() + ": de  " + salarioAnterior + " a " + nuevoSalario);
      }

    } catch (Exception e) {
      System.err.println("Error al modificar el salario: " + e.getMessage());
      if (tx != null) {
        tx.rollback();
      }
    } finally {
      if (session != null && session.isOpen()) {
        session.close();
      }
    }
  }

  public static void eliminarEmpleado(long id) {
    Session session = null;
    Transaction tx = null;
    try {
      session = HibernateUtil.getSessionFactory().openSession();

      //Operación CRUD.
      tx = session.beginTransaction();

      Empleado empleado = session.get(Empleado.class, id);

      if (empleado != null) {
        session.delete(empleado);
        tx.commit();
        System.out.println("Empleado " + empleado.getNombre() + " eliminado.");
      }

    } catch (Exception e) {
      System.err.println("Error al eliminar el empleado: " + e.getMessage());
      if (tx != null) {
        tx.rollback();
      }
    } finally {
      if (session != null && session.isOpen()) {
        session.close();
      }
    }
  }
  
  public static void eliminarDepartamento(long id) {
    Session session = null;
    Transaction tx = null;
    try {
      session = HibernateUtil.getSessionFactory().openSession();

      //Operación CRUD.
      tx = session.beginTransaction();

      Departamento departamento = session.get(Departamento.class, id);

      if (departamento != null) {
        session.delete(departamento);
        tx.commit();
        System.out.println("Departamento " + departamento.getNombre() + " eliminado.");
      }

    } catch (Exception e) {
      System.err.println("Error al eliminar el departamento: " + e.getMessage());
      if (tx != null) {
        tx.rollback();
      }
    } finally {
      if (session != null && session.isOpen()) {
        session.close();
      }
    }
  }
}
