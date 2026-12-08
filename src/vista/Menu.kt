package vista

import controlador.Buscar
import controlador.Excepciones
import controlador.Listados
import controlador.Registro
import modelo.Libro
import modelo.Prestamo
import modelo.Usuario

class Menu {

    fun mostrarMenu (){
        println("""
            ===== SISTEMA DE BIBLIOTECA =====
                0. Salir
                1. Registrar libro
                2. Registrar usuario
                3. Listar libros
                4. Listar usuarios
                5. Realizar préstamo
                6. Devolver libro
                7. Consultar préstamos activos
                8. Buscar libro
            Seleccione una opción:
        """.trimIndent())
    }

    fun menu (){
        var input: String
        val libros = mutableListOf<Libro>()
        val usuarios = mutableListOf<Usuario>()
        val prestamos = mutableListOf<Prestamo>()
        while (true){
            mostrarMenu()
            input = Excepciones.depuracionInput()
            when (input) {
                "0"->{
                    println("===== SALIR =====")
                    break
                }
                "1"->{
                    println("===== REGISTRAR LIBRO =====")
                    Registro.registrarLibro(libros)
                }
                "2"->{
                    println("===== REGISTRAR USUARIO =====")
                    Registro.registrarUsuario(usuarios)
                }
                "3"->{
                    println("===== LISTAR LIBROS =====")
                    Listados.listarLibros(libros)
                }
                "4"->{
                    println("===== LISTAR USUARIOS =====")
                    Listados.listarUsuarios(usuarios)
                }
                "5"->{
                    println("===== REALIZAR PRÉSTAMO =====")
                    Registro.registrarPrestamo(prestamos, libros, usuarios)
                }
                "6"->{
                    println("===== DEVOLVER LIBRO =====")
                    Registro.registrarDevolucion(prestamos, libros)
                }
                "7"->{
                    println("===== CONSULTAR PRÉSTAMOS ACTIVOS =====")
                    Listados.listarPrestamos(prestamos, libros, usuarios)
                }
                "8"->{
                    println("===== BUSCAR LIBRO =====")
                    buscarLibro(libros)
                }
                else ->{
                    if (Excepciones.depuracionInt(input)){
                        Excepciones.error("Opción no disponible.")
                    } else {
                        Excepciones.error("Tienes que introducir un número entero.")
                    }
                }
            }
        }
    }

    fun buscarLibro (libros: MutableList<Libro>) {
        if (libros.isEmpty()) {
            Excepciones.error("No hay libros registrados.")
            return
        }
        var input: String
        while (true){
            println("""
                    0. Salir
                    1. Por nombre
                    2. Por autor
                Seleccione una opcion:
            """.trimIndent())
            input = Excepciones.depuracionInput()
            when (input) {
                "0" ->{
                    println("===== SALIR =====")
                    return
                }
                "1" ->{
                    println("===== POR NOMBRE =====")
                    Buscar.porNombre(libros)
                }
                "2" ->{
                    println("===== POR AUTOR =====")
                    Buscar.porAutor(libros)
                }
                else -> {
                    if (Excepciones.depuracionInt(input)){
                        Excepciones.error("Opción no disponible.")
                    } else {
                        Excepciones.error("Tienes que introducir un número entero.")
                    }
                }
            }
        }
    }
}