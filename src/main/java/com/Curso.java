package com;

import com.example.Profesor;

public class Curso {
    private String nombreCurso;
    private Profesor profesorAsignado;

    public String toString() {
        String infoProfesor = (profesorAsignado != null) ? profesorAsignado.toString() : "No hay profesor asignado";
        return "Curso: " + nombreCurso + ", Profesor asignado: " + infoProfesor;
    }

    public Curso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
        this.profesorAsignado = null;
    
    }
    public void asignarProfesor(Profesor profesor) {
        this.profesorAsignado = profesor;
        if (profesor != null) {
            System.out.println("Profesor " + profesorAsignado + " asignado al curso " + nombreCurso);
        } else {
            System.out.println("No se puede asignar un profesor nulo.");
        }
        
    }
}