package Exercicio19

class ContaBancaria {

    var nomeTitular:String = ""

    private var saldo = 0.0

    fun depositar(valor: Double) {
        if (valor < 0) {
            println("Não é permitido depositar valor negativo")
        } else {
            saldo += valor
        }
    }

    fun saque(valor: Double) {
        if (valor < 0) {
            println("Não é permitido sacar valor negativo")
        } else {
            saldo -= valor
        }
    }

    fun verificarSaldo(): Double {
        return saldo
    }
}