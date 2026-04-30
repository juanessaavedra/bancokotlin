class Banco(
    val cliente1: Cliente,
    val cliente2: Cliente,
    val cliente3: Cliente
) {
    private val clientes = listOf(cliente1, cliente2, cliente3)

    fun operar() {
        println("\n Operaciones de ${cliente1.nombre}:")
        cliente1.depositar(1500.00)
        cliente1.extraer(200.00)

        println("\n Operaciones de ${cliente2.nombre}:")
        cliente2.depositar(800.00)
        cliente2.extraer(150.00)

        println("\n Operaciones de ${cliente3.nombre}:")
        cliente3.depositar(2200.00)
        cliente3.extraer(700.00)
    }

    fun depositosTotales(): Double {
        return clientes.sumOf { it.monto }
    }
}