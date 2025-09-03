package concesionario

import java.util.Scanner


fun crearVehiculos(): MutableList<Vehiculo> {
    val lista = mutableListOf<Vehiculo>()
    lista.add(Auto("Toyota", "Corolla", 2018))
    lista.add(Moto("Yamaha", "MT-07", 2020))
    return lista
}


fun mostrarDescripcion(vehiculos: List<Vehiculo>) {
    println("\nDescripción de vehículos:")
    vehiculos.forEach { println("- ${it.descripcion()}") }
}


fun ejecutarAcciones(vehiculos: List<Vehiculo>) {
    println("\nAcciones de los vehículos:")
    vehiculos.forEach {
        if (it is AccionVehiculo) {
            it.arrancar()
            it.frenar()
        } else {
            println("${it.descripcion()} no implementa AccionVehiculo")
        }
    }
}


fun agregarVehiculo(vehiculos: MutableList<Vehiculo>, tipo: Int, marca: String, modelo: String, anio: Int) {
    when (tipo) {
        1 -> vehiculos.add(Auto(marca, modelo, anio))
        2 -> vehiculos.add(Moto(marca, modelo, anio))
        else -> println("Tipo no reconocido (usa 1=Auto, 2=Moto)")
    }
}


fun listarVehiculos(vehiculos: List<Vehiculo>) {
    println("\nVehículos en el concesionario:")
    vehiculos.forEachIndexed { idx, v -> println("${idx + 1}) ${v.descripcion()}") }
}

fun main() {
    val scanner = Scanner(System.`in`)
    val vehiculos = crearVehiculos()
    var opcion: Int

    do {
        println("\n--- CONCESIONARIO (Menú) ---")
        println("1) Mostrar descripciones")
        println("2) Ejecutar acciones (arrancar/frenar)")
        println("3) Agregar vehículo")
        println("4) Listar vehículos")
        println("0) Salir")
        print("Elige una opción: ")

        opcion = try { scanner.nextLine().toInt() } catch (e: Exception) { -1 }

        when (opcion) {
            1 -> mostrarDescripcion(vehiculos)
            2 -> ejecutarAcciones(vehiculos)
            3 -> {
                print("Tipo (1=Auto, 2=Moto): ")
                val tipo = try { scanner.nextLine().toInt() } catch (e: Exception) { -1 }
                print("Marca: ")
                val marca = scanner.nextLine().ifBlank { "MarcaX" }
                print("Modelo: ")
                val modelo = scanner.nextLine().ifBlank { "ModeloX" }
                print("Año: ")
                val anio = try { scanner.nextLine().toInt() } catch (e: Exception) { 2025 }
                agregarVehiculo(vehiculos, tipo, marca, modelo, anio)
            }
            4 -> listarVehiculos(vehiculos)
            0 -> println("Saliendo...")
            else -> println("Opción inválida")
        }
    } while (opcion != 0)
}
