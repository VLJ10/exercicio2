package Exercicio20

open class Funcionario {
    var nome : String = ""

    var salario = 0.0

    open fun mostraSaldo(): Double {
        return salario
    }
}