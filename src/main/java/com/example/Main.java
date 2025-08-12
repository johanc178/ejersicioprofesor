package com.example;

import com.Curso;

public class Main {
    public static void main(String[] args) {
      
        Profesor profe1 = new Profesor("Ana Torres", "111222", 3200.0, 35, false);
        profe1.mostrarDatos();
        profe1.calcularIngresoAnual();
        profe1.calcularIngresoAnual(600.0);
        profe1.calcularIngresoAnual(8);
      
        Profesor profe2 = new Profesor("Luis Martínez", "333444", 2700.0);
        profe2.mostrarDatos();
        profe2.revisarCargaHoraria();
        profe2.revisarCargaHoraria(5);
   
        Profesor profe3 = new Profesor();
        profe3.mostrarDatos();
        profe3.calcularHorasAnuales();
       
        Profesor profe4 = new Profesor("Sofía Ramírez", "555666");
        profe4.mostrarDatos();
        profe4.actualizarHorasPorSemana(25);

        Curso curso1 = new Curso("Biología");
        curso1.asignarProfesor(profe1);

        Curso curso2 = new Curso("Geografía");
        curso2.asignarProfesor(profe2);

        Curso curso3 = new Curso("Arte");
        curso3.asignarProfesor(profe3);

        Curso curso4 = new Curso("Literatura");
        curso4.asignarProfesor(profe4);
    }
}