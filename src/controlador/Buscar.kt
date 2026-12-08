package controlador

import modelo.Libro

object Buscar {
    fun porNombre(libros: MutableList<Libro>){
        var input: String
        while (true){
            println("Introduce el nombre del libro: (Escribe SALIR para salir)")
            input = Excepciones.depuracionInput()
            if (input.equals("SALIR", ignoreCase = true)) return
            if (input.equals("")){
                Excepciones.error("No puedes dejar el campo vacío.")
            } else {
                break
            }
        }
        var cont: Boolean = false
        for (libro in libros){
            if (libro.titulo.contains(input, ignoreCase = true)){
                cont = true
                val disponible: String
                if (libro.disponible) {
                    disponible = "Disponible"
                } else {
                    disponible = "Prestado"
                }
                println("id: ${libro.id} - ${libro.titulo} - ${libro.autor} - ${disponible}")
            }
        }
        if (!cont){
            Excepciones.error("Ningún elemento coincide con la búsqueda.")
        }
    }

    fun porAutor(libros: MutableList<Libro>){
        var input: String
        while (true){
            println("Introduce el nombre del autor: (Escribe SALIR para salir)")
            input = Excepciones.depuracionInput()
            if (input.equals("SALIR", ignoreCase = true)) return
            if (input.equals("")){
                Excepciones.error("No puedes dejar el campo vacío.")
            } else {
                break

            }
        }
        var cont: Boolean = false
        for (libro in libros){
            if (libro.autor.contains(input, ignoreCase = true)){
                cont = true
                val disponible: String
                if (libro.disponible) {
                    disponible = "Disponible"
                } else {
                    disponible = "Prestado"
                }
                println("id: ${libro.id} - ${libro.titulo} - ${libro.autor} - ${disponible}")
            }
        }
        if (!cont){
            Excepciones.error("Ningún elemento coincide con la búsqueda.")
        }
    }
}