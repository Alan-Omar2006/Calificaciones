package com.example.practica1

import kotlinx.serialization.descriptors.PrimitiveKind;

class AnalizadorCalificaciones {

    var Calificaciones =mutableListOf<Float>();

    fun AgregarCalificacion(calificacion: Float) {

        Calificaciones.add(calificacion);

    }


    fun CalcularPromedio():Float{

        return if (Calificaciones.isNotEmpty()){

            Calificaciones.average().toFloat()
        } else 0f
    }


    fun ContarAprobadas(): Int {
        return Calificaciones.count {it>=7}
    }


    fun ContarReprobadas(): Int{
        return Calificaciones.count{it<7};
    }


    fun CalificacionMaxima(): Float? {

        return Calificaciones.maxOrNull();
    }


    fun CalificacionMinima(): Float? {
        return Calificaciones.minOrNull();
    }

}