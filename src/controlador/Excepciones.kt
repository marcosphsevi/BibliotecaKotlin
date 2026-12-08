package controlador

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import kotlin.system.exitProcess
import java.time.format.DateTimeParseException

object Excepciones {
    fun depuracionInput (): String {
        val input: String?
        input = readlnOrNull()?.trim()
        if (input.equals(null)){
            exitProcess(0)
        }else{
            return input!!
        }
    }

    fun depuracionInt (input: String?): Boolean{
        try {
            input!!.toInt()
            return true
        } catch (e: NumberFormatException) {
            return false
        }
    }

    fun depuracionDouble (input: String?): Boolean{
        try {
            input!!.toDouble()
            return true
        } catch (e: NumberFormatException){
            return false
        }
    }

    fun depuracionFecha (input: String): Boolean{
        val regex = Regex("""(\d{2})[/-](\d{2})[/-](\d{4})""")
        val coincidencia = regex.matches(input)
        if (!coincidencia) return false

        val fechaNormalizada = input.replace("-", "/")
        val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")

        try {
            LocalDate.parse(fechaNormalizada, formatter)
            return true
        } catch (e: DateTimeParseException) {
            return false
        }
    }

    fun error(mensaje: String) {
        println("\u001B[31mERROR: $mensaje\u001B[0m")
    }
}