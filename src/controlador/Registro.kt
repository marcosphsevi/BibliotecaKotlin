package controlador

import modelo.Libro
import modelo.Prestamo
import modelo.Usuario

object Registro {
    fun registrarLibro (libros: MutableList<Libro>) {
        var input: String
        val idLibro: Int
        val nombreLibro: String
        val autorLibro: String
        while (true){
            println("Introduce el identificador del libro (Escribe SALIR para salir): ")
            input = Excepciones.depuracionInput()
            if (input.equals("SALIR", ignoreCase = true)) return
            if (!Excepciones.depuracionInt(input)){
                Excepciones.error("Introduce un número entero.")
            } else {
                val idRep = libros.any{it.id == input.toInt()}
                if (idRep){
                    Excepciones.error("Ya hay un libro registrado con ese id.")
                } else {
                    idLibro = input.toInt()
                    break
                }
            }
        }
        while (true){
            println("Introduce el título del libro (Escribe SALIR para salir): ")
            input = Excepciones.depuracionInput()
            if (input.equals("SALIR", ignoreCase = true)) return
            if (input.equals("")){
                Excepciones.error("No puedes dejar el campo vacío.")
            } else {
                nombreLibro = input
                break
            }
        }
        while (true){
            println("Introduce el autor del libro (Escribe SALIR para salir)")
            input = Excepciones.depuracionInput()
            if (input.equals("SALIR", ignoreCase = true)) return
            if (input.equals("")){
                Excepciones.error("No puedes dejar el campo vacío.")
            } else {
                autorLibro = input
                break
            }
        }
        libros.add(Libro(idLibro, nombreLibro, autorLibro))
        println("Libro registrado correctamente")
    }

    fun registrarUsuario (usuarios: MutableList<Usuario>) {
        var input: String
        val idUsuario: Int
        val nombreUsuario: String
        val apellidosUsuario: String
        while (true){
            println("Introduce el identificador del usuario (Escribe SALIR para salir): ")
            input = Excepciones.depuracionInput()
            if (input.equals("SALIR", ignoreCase = true)) return
            if (!Excepciones.depuracionInt(input)){
                Excepciones.error("Introduce un número entero.")
            } else {
                val idRep = usuarios.any{it.id == input.toInt()}
                if (idRep){
                    Excepciones.error("Ya hay un usuario registrado con ese id.")
                } else {
                    idUsuario = input.toInt()
                    break
                }
            }
        }
        while (true){
            println("Introduce el nombre del usuario (Escribe SALIR para salir): ")
            input = Excepciones.depuracionInput()
            if (input.equals("SALIR", ignoreCase = true)) return
            if (input.equals("")){
                Excepciones.error("No puedes dejar el campo vacío.")
            } else {
                nombreUsuario = input
                break
            }
        }
        while (true){
            println("Introduce los apellidos del usuario (Escribe SALIR para salir): ")
            input = Excepciones.depuracionInput()
            if (input.equals("SALIR", ignoreCase = true)) return
            if (input.equals("")){
                Excepciones.error("No puedes dejar el campo vacío.")
            } else {
                apellidosUsuario = input
                break
            }
        }
        usuarios.add(Usuario(idUsuario, nombreUsuario, apellidosUsuario))
        println("Usuario registrado correctamente")
    }

    fun registrarPrestamo (prestamos: MutableList<Prestamo>, libros: MutableList<Libro>, usuarios: MutableList<Usuario>) {
        var input: String
        val idLibro: Int
        val idUsuario: Int
        val fechaPrestamo: String
        val libro: Libro
        while (true){
            println("Introduce el id del libro (Escribe SALIR para salir): ")
            input = Excepciones.depuracionInput()
            if (input.equals("SALIR", ignoreCase = true)) return
            if (!Excepciones.depuracionInt(input)){
                Excepciones.error("Tienes que introducir un número entero.")
                continue
            }
            val librosel = libros.find { it.id == input.toInt()}
            if (librosel == null) {
                Excepciones.error("El libro no está registrado, elige otro.")
            } else if (!librosel.disponible) {
                Excepciones.error("El libro ya tiene un préstamo activo, elige otro.")
            } else {
                idLibro = input.toInt()
                libro = librosel
                break
            }
        }
        while (true){
            println("Introduce el id del usuario (Escribe SALIR para salir): ")
            input = Excepciones.depuracionInput()
            if (input.equals("SALIR", ignoreCase = true))return
            if (!Excepciones.depuracionInt(input)){
                Excepciones.error("Tienes que introducir un número entero.")
                continue
            }
            val usuario = usuarios.find { it.id == input.toInt()}
            if (usuario == null) {
                Excepciones.error("El usuario no está registrado, elige otro.")
            } else {
                idUsuario = input.toInt()
                break
            }
        }
        while (true){
            println("Introduce la fecha del prestamo en formato dd/mm/YYYY (Escribe SALIR para salir): ")
            input = Excepciones.depuracionInput()
            if (input.equals("SALIR", ignoreCase = true)) return
            if (!Excepciones.depuracionFecha(input)){
                Excepciones.error("Fecha no válida.")
            } else {
                fechaPrestamo = input
                break
            }
        }
        libro.disponible = false
        prestamos.add(Prestamo(idLibro, idUsuario, fechaPrestamo))
        println("Préstamo registrado correctamente.")
    }

    fun registrarDevolucion (prestamos: MutableList<Prestamo>, libros: MutableList<Libro>) {
        var input: String
        while (true){
            println("Introduce el identificador del libro (Escribe SALIR para salir): ")
            input = Excepciones.depuracionInput()
            if (input.equals("SALIR", ignoreCase = true))return
            if (!Excepciones.depuracionInt(input)){
                Excepciones.error("Tienes que introducir un número entero.")
                continue
            }
            val libro = libros.find { it.id == input.toInt()}
            if (libro == null) {
                Excepciones.error("El libro seleccionado no existe.")
            } else if (libro.disponible){
                Excepciones.error("El libro tiene que estar actualmente prestado")
            } else {
                libro.disponible = true
                val prestamo = prestamos.find { it.idLibro == libro.id && !it.devuelto }
                prestamo?.devuelto = true
                println("Libro devuelto correctamente.")
                break
            }
        }
    }
}