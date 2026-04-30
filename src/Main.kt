fun main() {
    val cliente1 = Cliente("Ana García",   1000.00)
    val cliente2 = Cliente("Luis Martínez", 500.00)
    val cliente3 = Cliente("María López",  2000.00)

    val banco = Banco(cliente1, cliente2, cliente3)

    println("Saldos iniciales")
    banco.cliente1.imprimir()
    banco.cliente2.imprimir()
    banco.cliente3.imprimir()

    banco.operar()

    println("\n── Saldos finales ──")
    banco.cliente1.imprimir()
    banco.cliente2.imprimir()
    banco.cliente3.imprimir()

    println("\nTotal en el banco: \$${"%,.2f".format(banco.depositosTotales())}")
}