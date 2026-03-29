fun main(){

    val nomes = mutableListOf<String>()
    val precos = mutableListOf<Double>()




    while (true) {


        println("  =====Lista de Supermercado===== ")
        println("1- Adicionar mercadoria")
        println("2- Remover mercadoria")
        println("3- Alterar preços das mercadorias")
        println("4- Exibir lista de itens no estoque")
        println("5- Sair")

        val opcao = readlnOrNull()?.toIntOrNull()

        when (opcao) {

            1 -> {
                println("Digite o nome de qual mercadoria quer adicionar")
                val nome = readlnOrNull() ?: ""

                println("Digite o preço do produto $nome :  ")
                val preco = readlnOrNull()?.toDoubleOrNull()

                if (preco != null && nome.isNotBlank()) {
                    nomes.add(nome)
                    precos.add(preco)

                    println("Produto adicionado com Sucesso!")
                } else{
                    println("Produto e preço inválido!")
                }
            }

            2 -> {

                if (nomes.isEmpty()) {
                    println("A lista está vazia")
                } else {
                    println("Produtos no estoque: ")
                    for (i in nomes.indices) {
                        println("${i + 1} - ${nomes[i]} | R$ ${precos[i]}")
                    }



                    println("Digite o número do produto que deseja remover: ")
                    val indice = readlnOrNull()?.toIntOrNull()



                    if (indice != null && indice in 1..nomes.size) {
                        val nomeRemovido = nomes.removeAt(indice - 1)
                        precos.removeAt(indice - 1)

                        println("Produto '$nomeRemovido' removido com sucesso!")
                    } else {
                        println("Índice inválido!")
                    }
                }
            }

            3 -> {
                if (nomes.isEmpty()) {
                    println("A lista está vazia ")
                } else {
                    println("Produtos no estoque:  ")
                    for (i in nomes.indices) {
                        println("${i + 1} - ${nomes[i]} | R$ ${precos[i]}")
                    }

                    println("Digite o número do item ao qual deseja alterar o preço:  ")
                    val indice = readlnOrNull()?.toIntOrNull()

                    if (indice != null && indice in  1..nomes.size) {

                        println("Qual será o novo preço deste produto? ")
                        val novoPreco = readlnOrNull()?.toDoubleOrNull()

                        if (novoPreco != null) {
                            precos[indice - 1] = novoPreco

                            println("O preço do produto agora é $novoPreco!")

                        }else{
                            println("Preço inválido! Digite um número válido.")
                        }





                    }




                }

            }


            4 -> {
                if (nomes.isEmpty()) {
                    println("Sua lista está vazia")
                } else{
                    println("===Lista de Compras===")
                    for (i in nomes.indices) {
                        println("${i + 1} - ${nomes[i]} | R$ ${precos[i]}")
                    }

                }

            }

            5 -> {
                break

            }

            else -> {
                println("Opção inválida! Digite um número de 1 a 5")
            }




        }





    }



}
