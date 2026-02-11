package Exercicio20

class Gerente: Funcionario() {


    override fun mostraSaldo(): Double {

        return  salario + (salario * 0.2)
    }
}