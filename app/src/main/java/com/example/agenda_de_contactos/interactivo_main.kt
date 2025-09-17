package com.example.agenda_de_contactos

fun main() {
    val agenda = Agenda()
    var salir = false

    do {
        println("\n*** Mi Agenda ***")
        println("1. Anadir nuevo contacto")
        println("2. Mostrar todos los contactos")
        println("3. Buscar contacto")
        println("4. Salir")
        print("Elige una opcion: ")

        val opcion = readLine()?.toIntOrNull()

        when (opcion) {
            1 -> {
                print("Ingresa el nombre del contacto :")
                val nombre = readLine() ?: ""
                print("Ingresa el telefono del contacto: ")
                val telefono = readLine() ?: ""
                agenda.agregarContacto(nombre, telefono)
            }
            2 -> {
                agenda.mostrarTodosLosContactos()
            }
            3 -> {
                print("Ingresa el nombre del contacto a buscar : ")
                val nombre = readLine() ?: " "
                val contactoEncontrado = agenda.buscarContacto(nombre)
                if (contactoEncontrado != null) {
                    println("Contacto encontrado: Nombre: ${contactoEncontrado.nombre}, Telefono: ${contactoEncontrado.telefono}")
                } else {
                    println("No se encontro el contacto '$nombre'.")
                }
            }
            4 -> {
                println("Saliendo de la agenda.Hasta la proxima!!!")
                salir = true
            }
            else -> {
                println("Opcion no valida. Porfa, elige una opcion del 1 al 4")
            }
        }
    } while (!salir)
}