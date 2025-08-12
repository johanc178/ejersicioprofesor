package com.example;

public class Profesor {
    private String nombre;
    private String idDocente;
    private double sueldoMensual;
    private int horasPorSemana;
    private boolean jornadaCompleta;

    public Profesor(String nombre, String idDocente, double sueldoMensual, int horasPorSemana,
            boolean jornadaCompleta) {
        this.nombre = nombre;
        this.idDocente = idDocente;
        this.sueldoMensual = sueldoMensual;
        this.horasPorSemana = horasPorSemana;
        this.jornadaCompleta = jornadaCompleta;
    }

    public Profesor(String nombre, String idDocente, double sueldoMensual) {
        this.nombre = nombre;
        this.idDocente = idDocente;
        this.sueldoMensual = sueldoMensual;
        this.horasPorSemana = 20;
        this.jornadaCompleta = false;
    }

    public Profesor() {
        this.nombre = "No asignado";
        this.idDocente = "Sin registro";
        this.sueldoMensual = 0.0;
        this.horasPorSemana = 0;
        this.jornadaCompleta = false;
    }

    public Profesor(String nombre, String idDocente) {
        this.nombre = nombre;
        this.idDocente = idDocente;
        this.sueldoMensual = 0.0;
        this.horasPorSemana = 10;
        this.jornadaCompleta = false;
    }

    public void mostrarDatos() {
        System.out.println("Docente: " + nombre);
        System.out.println("Identificación: " + idDocente);
        System.out.println("Sueldo mensual: " + sueldoMensual);
        System.out.println("Horas por semana: " + horasPorSemana);
        System.out.println("Jornada completa: " + (jornadaCompleta ? "Sí" : "No"));
    }

    public void calcularIngresoAnual() {
        System.out.println("Ingreso anual: " + sueldoMensual * 12);
    }

    public void calcularIngresoAnual(double bonoAnual) {
        System.out.println("Ingreso anual con bono: " + ((sueldoMensual * 12) + bonoAnual));
    }

    public void calcularIngresoAnual(int cantidadMeses) {
        System.out.println("Ingreso por " + cantidadMeses + " meses: " + (sueldoMensual * cantidadMeses));
    }

    public void calcularHorasAnuales() {
        System.out.println("Total de horas al año: " + (horasPorSemana * 40));
    }

    public void actualizarHorasPorSemana(int horas) {
        if (horas > 40) {
            System.out.println("Supera el máximo de horas permitidas por semana");
        } else {
            this.horasPorSemana = horas;
            System.out.println("Horas por semana modificadas a: " + horas);
        }
    }

    public void revisarCargaHoraria() {
        if (horasPorSemana <= 20) {
            System.out.println("Carga horaria adecuada");
        } else {
            System.out.println("Carga horaria elevada");
        }
    }

    public void revisarCargaHoraria(int limiteHoras) {
        if (horasPorSemana <= limiteHoras) {
            System.out.println("Carga horaria adecuada");
        } else {
            System.out.println("Carga horaria elevada");
        }
    }

    public String toString() {
        return nombre;
    }
}