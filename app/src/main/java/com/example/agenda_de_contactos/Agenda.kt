package com.example.agenda_de_contactos

class Agenda {
    private val contactos = mutableListOf<Contacto>()

    fun agregarContacto(nombre: String, telefono:String) {
        contactos.add(Contacto(nombre, telefono))
        println("Contacto '$nombre' agregado con exito")
    }

    fun mostrarTodosLosContactos() {
        if (contactos.isEmpty()) {
            println("No hay contactos en la agenda")
        } else {
            println("\n*** Lista de Contactos ***")
            for (i in 0 until contactos.size) {
                val contacto = contactos[i]
                println("${i + 1}. Nombre: ${contacto.nombre} - Teléfono: ${contacto.telefono}")
            }
            println("--------------------------\n")
        }
    }

    fun buscarContacto(nombre: String): Contacto? {
        for (contacto in contactos) {
            if (contacto.nombre == nombre) {
                return contacto
            }
        }
        return null
    }
}