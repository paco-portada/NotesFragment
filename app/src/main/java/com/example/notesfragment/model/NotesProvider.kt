package com.example.notesfragment.model

class NotesProvider {
    companion object {
        //Se construye la lista de notas
        var list = mutableListOf<Note>(
            Note("Compras", "Comprar una cubierta para la bici"),
            Note("Supermercado", "Comprar frutas y verduras"),
            Note("Médico", "Pedir cita al médico"),
            Note("Trabajo", "Preparar ejercicios"),
            Note("Excursión", "Planificar la excursión del fin de semana")
        )
    }
}