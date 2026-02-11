import Exercicio18.Produto
import Exercicio20.Funcionario
import Exercicio20.Gerente

/*
fun main() {
    val preco = intArrayOf(10, 20 ,30)
    mediaIdade(preco)
    calculoFatoreal(20)

    val pessoa = Pessoa()
    pessoa.nome = "Van Dijk"
    pessoa.idade = 34
    pessoa.cidade = "Holanda"
    pessoa.message()

    val arrayProdutos = arrayOf(
        Produto("Maça", 2.99),
        Produto("Banana", 4.99)
    )
    produtoCaro(arrayProdutos)
}

 */
/*
fun main () {
    var titular = ContaBancaria()

    titular.nomeTitular = "Vinicius"
    titular.depositar(500.0)

    println(titular.verificarSaldo())

    titular.saque(100.0)
    println(titular.verificarSaldo())

}

 */

fun main () {
    val funcionario = Funcionario()
    funcionario.nome = "Cleidosvaldo"
    funcionario.salario = 1000.0

    println(funcionario.mostraSaldo())

    val gerente = Gerente()
    gerente.nome = "Cristian"
    gerente.salario = 2000.0

    println("Salario gerente ${gerente.mostraSaldo()}")


}
// Exercicio 12
fun contaMultiplos () {
    val range = (1 .. 100).toList()

    /*for (numero in range) {
        if (numero % 3 == 0 && numero % 5 == 0) {
            println("batatinha Quente")
            println("$numero é multiplo de 3 e 5")

        } else if (numero % 5 == 0) {
            println("Quente")
            println("$numero é multiplo de 5")
        } else if (numero % 3 == 0) {
            println("batatinha")
            println("$numero é multiplo de 3")
        } else {
            println()
            println("$numero n")
            println()
        }
    }

     */

    for (numero in range) {
        println(numero)
        if (numero % 3 == 0) print("Batata")
        if (numero % 5 == 0) print("Quente")
        println()
    }
}

// Exercicio 13
fun listaImpar() {
    val range = (1 .. 50).toList()

    var impar = mutableListOf<Int>()

    for (numero in range) {
        if (numero % 2 == 1) {
            impar.add(numero)
        }
    }
    println(impar)
}

// Exercicio 14
fun somaValores (array: DoubleArray) {
    var total = 0.0

    for (numero in array) {
        total += numero
    }
    println("Total da compra R$$total")

}

// Exercicio 15
fun mediaIdade (array: IntArray) {

    var totalIdade = 0

    val maioresIdade = array.filter { it >= 18 }

    var i = 0
    for (numero in maioresIdade) {
        totalIdade += numero

        if (i == maioresIdade.size - 1) {
            val mediaIdade = totalIdade / maioresIdade.size
            println("Valor de i = $i, tamanho do array = ${maioresIdade.size}")
            println("A media de idade é $mediaIdade")
        }else {
            i++
        }

    }
}

// Exercicio 16
fun calculoFatoreal (nun: Long) {
    var total = 1L

    for (numero in 1 .. nun) {
        total *= numero
    }
    println("Total do $nun! = $total")
}

// Função Exercicio 18
fun produtoCaro (array: Array<Produto>) {

    var valor = array[0]

    for (numero in array) {
        if (numero.preco > valor.preco) {
            valor = numero
        }
    }
    println("O produto mais caro é: ${valor.nome}")
}

