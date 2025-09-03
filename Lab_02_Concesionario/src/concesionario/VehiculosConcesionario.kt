package concesionario


abstract class Vehiculo {
    abstract val marca: String
    abstract val modelo: String
    abstract val anio: Int


    open fun descripcion(): String = "$marca $modelo ($anio)"
}


interface AccionVehiculo {
    fun arrancar()
    fun frenar()
}


class Auto(
    override val marca: String,
    override val modelo: String,
    override val anio: Int
) : Vehiculo(), AccionVehiculo {
    override fun arrancar() {
        println("$marca $modelo: arrancando con llave")
    }

    override fun frenar() {
        println("$marca $modelo: frenando ")
    }
}


class Moto(
    override val marca: String,
    override val modelo: String,
    override val anio: Int
) : Vehiculo(), AccionVehiculo {
    override fun arrancar() {
        println("$marca $modelo: arrancando (patada o eléctrico)")
    }

    override fun frenar() {
        println("$marca $modelo: frenando con freno delantero y trasero")
    }
}
