class Cliente(val nombre: String, var monto: Double) {

    fun depositar(cantidad: Double) {
        if (cantidad > 0) {
            monto += cantidad
            println("Depósito de $${"%.2f".format(cantidad)} realizado. Saldo actual: $${"%.2f".format(monto)}")
        } else {
            println("La cantidad a depositar debe ser mayor a 0.")
        }
    }

    fun extraer(cantidad: Double) {
        when {
            cantidad <= 0 -> println("La cantidad a extraer debe ser mayor a 0.")
            cantidad > monto -> println(" Fondos insuficientes. Saldo disponible: $${"%.2f".format(monto)}")
            else -> {
                monto -= cantidad
                println("  ✔ Extracción de $${"%.2f".format(cantidad)} realizada. Saldo actual: $${"%.2f".format(monto)}")
            }
        }
    }

    fun imprimir() {
        println("Cliente: $nombre | Saldo: $${"%.2f".format(monto)}")
    }
}