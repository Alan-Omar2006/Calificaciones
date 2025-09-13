package com.example.practica1

fun main(){

    val analizador = AnalizadorCalificaciones();

    println("Ingrese 7 calificaciones:")

    for (i in 1..7) {
        print("Calificacion $i: ")
        val calificacion = readln().toFloat();
        analizador.AgregarCalificacion(calificacion);
    }

    println("Promedio final: ${analizador.CalcularPromedio()}");
    println("Numero de materias aprobadas: ${analizador.ContarAprobadas()}");
    println("Numero de materias reprobadas: ${analizador.ContarReprobadas()}");
    println("Calificacion más alta: ${analizador.CalificacionMaxima()}");
    println("Calificacion más baja: ${analizador.CalificacionMinima()}");
}

