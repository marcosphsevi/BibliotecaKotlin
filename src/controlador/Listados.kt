package controlador

import modelo.Libro
import modelo.Prestamo
import modelo.Usuario

object Listados {
    fun listarLibros (libros: MutableList<Libro>) {
        if (libros.isEmpty()) {
            Excepciones.error("No hay libros registrados.")
            return
        }
        libros.sortBy { it.id }
        for (libro in libros) {
            val disponible: String
            if (libro.disponible) {
                disponible = "Disponible"
            } else {
                disponible = "Prestado"
            }
            println("id: ${libro.id} - ${libro.titulo} - ${libro.autor} - ${disponible}")
        }
    }

    fun listarUsuarios (usuarios: MutableList<Usuario>) {
        if (usuarios.isEmpty()) {
            Excepciones.error("No hay usuarios registrados.")
            return
        }
        usuarios.sortBy { it.id }
        for (usuario in usuarios) {
            println("id: ${usuario.id} - ${usuario.nombre} ${usuario.apellidos}")
        }
    }

    fun listarPrestamos (prestamos: MutableList<Prestamo>, libros: MutableList<Libro>, usuarios: MutableList<Usuario>) {
        if (prestamos.isEmpty()) {
            Excepciones.error("No hay prestamos registrados.")
            return
        }
        var i: Int = 0
        for (prestamo in prestamos){
            if (!prestamo.devuelto){
                i++
                val libro: Libro? = libros.find {it.id ==  prestamo.idLibro}
                val usuario: Usuario? = usuarios.find {it.id == prestamo.idUsuario}
                println("""
                    Prestamo $i:
                        Libro: ${libro!!.titulo}
                        Usuario: ${usuario!!.nombre} ${usuario.apellidos}
                        Fecha Prestamo: ${prestamo.fechaPrestamo}

                    ============
                """.trimIndent())
            }
        }
        if (i == 0){
            Excepciones.error("No hay prestamos activos.")
        }
    }

}