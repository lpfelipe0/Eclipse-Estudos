package listas;

/*
ArrayList: é uma estrutura que permite armazenar vários elementos
em uma única variável, aumentando ou diminuindo de tamanho conforme
a necessidade. Diferentemente dos vetores (arrays), não precisamos
definir antecipadamente quantos elementos ela terá.
*/
import java.util.ArrayList;

/*
 * Importação da interface List.
 *
 * List representa uma lista de elementos e define operações como
 * adicionar, remover, consultar e pesquisar elementos.
 *
 * Utilizamos List como tipo da variável e ArrayList como implementação.
 * Isso permite trabalhar com a lista sem depender diretamente de uma
 * implementação específica.
 */
import java.util.List;

/*
 * Importação da classe Collectors.
 *
 * Ela oferece ferramentas para coletar e organizar os resultados
 * de operações realizadas com Streams.
 *
 * Neste programa, será utilizada para transformar o resultado de
 * uma filtragem em uma nova lista.
 */
import java.util.stream.Collectors;

// Declaração da classe principal do programa.
public class Program {

    /*
     * Método principal (main).
     *
     * É o ponto de entrada do programa Java.
     * Quando executamos o programa, o Java começa a execução
     * por este método.
     *
     * public: permite que o método seja acessado de qualquer lugar.
     * static: permite executar o método sem criar um objeto da classe.
     * void: indica que o método não retorna nenhum resultado.
     * String[] args: permite receber argumentos externos na execução.
     */
    public static void main(String[] args) {

        /*
         * Criação de uma lista de Strings chamada "list".
         *
         * List<String>:
         * Indica que a lista armazenará somente textos (Strings).
         *
         * list:
         * É o nome da variável que utilizaremos para acessar a lista.
         *
         * new ArrayList<>():
         * Cria uma nova lista na memória.
         *
         * Os sinais <> são chamados de diamante (diamond operator).
         * Eles permitem que o Java identifique automaticamente
         * o tipo dos elementos com base na declaração List<String>.
         *
         * IMPORTANTE:
         * Diferentemente de um vetor (array), o ArrayList pode
         * aumentar ou diminuir de tamanho automaticamente.
         */
        List<String> list = new ArrayList<>();

        /*
         * ADICIONANDO ELEMENTOS NA LISTA.
         *
         * O método add() adiciona um novo elemento ao final da lista.
         *
         * Como nossa lista está vazia, Maria será o primeiro elemento.
         * Cada elemento recebe automaticamente um índice (posição),
         * começando sempre pelo número zero.
         */
        list.add("Maria");

        // Adiciona Marcos ao final da lista.
        list.add("Marcos");

        /*
         * O método add() também permite informar a posição onde
         * queremos inserir um elemento.
         *
         * add(0, "Phillip Mountain"):
         *
         * 0 = posição (índice) onde o elemento será inserido.
         *
         * "Phillip Mountain" = texto que será armazenado.
         *
         * Como estamos inserindo na posição zero, o elemento
         * será colocado no início da lista.
         *
         * ATENÇÃO:
         * Os elementos que já estavam na lista serão deslocados
         * uma posição para a direita.
         */
        list.add(0, "Phillip Mountain");

        // Adiciona Billy ao final da lista.
        list.add("Billy");

        // Adiciona Genne Simons ao final da lista.
        list.add("Genne Simons");

        // Adiciona Chris ao final da lista.
        list.add("Chris");

        // Adiciona Bomberman ao final da lista.
        list.add("Bomberman");

        // Adiciona Jack Bottle ao final da lista.
        list.add("Jack Bottle");

        /*
         * O método size() informa quantos elementos existem atualmente
         * dentro da lista.
         *
         * Neste momento temos 8 elementos.
         *
         * IMPORTANTE:
         * size() retorna a quantidade de elementos, e não o índice
         * do último elemento.
         *
         * Como os índices começam em zero, o último índice será 7,
         * mesmo existindo 8 elementos.
         */
        System.out.println(list.size());

        /*
         * PERCORRENDO A LISTA COM FOR-EACH.
         *
         * O for-each permite percorrer todos os elementos da lista
         * sem precisar controlar os índices manualmente.
         *
         * String x:
         * Cria uma variável chamada x, do tipo String.
         * Essa variável receberá um elemento da lista a cada repetição.
         *
         * : list:
         * Indica que queremos percorrer todos os elementos da lista.
         *
         * A cada repetição, o Java pega um elemento da lista,
         * coloca dentro da variável x e executa o código interno.
         *
         * O processo termina automaticamente quando todos os
         * elementos tiverem sido percorridos.
         */
        for (String x : list) {

            // Exibe na tela o elemento que está armazenado em x.
            System.out.println(x);

        } // Fim do primeiro for-each.

        // Imprime uma linha para separar visualmente os resultados.
        System.out.println("--------------------------");

        /*
         * REMOVENDO ELEMENTOS COM removeIf().
         *
         * O método removeIf() percorre a lista e remove todos os
         * elementos que atendem à condição informada.
         *
         * Dentro dos parênteses temos:
         *
         * x -> x.charAt(0) == 'M'
         *
         * Essa expressão é uma expressão lambda.
         *
         * x:
         * Representa cada elemento da lista que está sendo analisado.
         *
         * ->:
         * É o operador lambda. Ele separa o parâmetro da operação
         * que será executada.
         *
         * x.charAt(0):
         * O método charAt() pega um caractere de uma String
         * de acordo com sua posição.
         *
         * Como a posição começa em zero, charAt(0) pega
         * a primeira letra do nome.
         *
         * == 'M':
         * Verifica se a primeira letra do nome é a letra M.
         *
         * Se a condição for verdadeira, o elemento será removido.
         *
         * EXEMPLO:
         * Maria -> primeira letra M -> será removida.
         * Marcos -> primeira letra M -> será removida.
         * Billy -> primeira letra B -> permanecerá.
         *
         * IMPORTANTE:
         * O método modifica a própria lista original.
         * Ele não cria uma nova lista.
         */
        list.removeIf(x -> x.charAt(0) == 'M');

        /*
         * Percorre novamente a lista utilizando o for-each.
         *
         * Agora serão exibidos somente os elementos que sobraram
         * depois da remoção dos nomes que começavam com M.
         */
        for (String x : list) {

            // Exibe cada elemento que permaneceu na lista.
            System.out.println(x);

        } // Fim do segundo for-each.

        // Imprime uma linha separadora.
        System.out.println("--------------------------");

        /*
         * PESQUISANDO A POSIÇÃO DE UM ELEMENTO COM indexOf().
         *
         * O método indexOf() procura um elemento dentro da lista
         * e informa em qual índice ele está localizado.
         *
         * list.indexOf("Bob"):
         * Procura o texto "Bob" dentro da lista.
         *
         * Se encontrar, retorna o índice (posição) do elemento.
         *
         * Se não encontrar, retorna -1.
         *
         * O resultado é concatenado com o texto "Index of Bob: "
         * e exibido no console.
         *
         * IMPORTANTE:
         * A pesquisa considera o conteúdo do texto, diferenciando
         * letras maiúsculas de minúsculas.
         */
        System.out.println("Index of Bob: " + list.indexOf("Bob"));

        /*
         * Faz uma nova pesquisa utilizando indexOf().
         *
         * Neste caso, procura o elemento "Marco".
         *
         * Como não existe nenhum elemento com esse nome exato
         * na lista, o resultado será -1.
         *
         * Atenção:
         * A lista possui "Marcos", mas não possui "Marco".
         * O indexOf() não considera nomes parecidos como iguais.
         */
        System.out.println("Index of Marco: " + list.indexOf("Marco"));

        // Imprime uma linha separadora.
        System.out.println("--------------------------");

        /*
         * TRABALHANDO COM STREAM E FILTER().
         *
         * Aqui estamos criando uma nova lista chamada "result".
         *
         * List<String>:
         * Indica que a variável result armazenará uma lista de textos.
         *
         * list.stream():
         * Cria um fluxo de dados (Stream) a partir dos elementos
         * da lista original.
         *
         * Uma Stream permite realizar operações nos elementos,
         * como filtrar, transformar e pesquisar informações.
         *
         * .filter():
         * É utilizado para selecionar somente os elementos
         * que atendem a uma determinada condição.
         *
         * x -> x.charAt(0) == 'A':
         * Verifica se a primeira letra de cada elemento é A.
         *
         * Somente os elementos que atenderem a essa condição
         * continuarão no fluxo.
         *
         * .collect(Collectors.toList()):
         * Reúne os elementos aprovados pelo filtro e transforma
         * o resultado em uma nova lista.
         *
         * IMPORTANTE:
         * A variável result recebe uma NOVA LISTA.
         * A lista original (list) não é modificada pelo filter().
         */
        List<String> result = list.stream()
                .filter(x -> x.charAt(0) == 'A')
                .collect(Collectors.toList());

        /*
         * Percorre a nova lista chamada result.
         *
         * Somente os elementos que começam com a letra A
         * serão exibidos.
         *
         * Como atualmente não existe nenhum nome começando com A
         * na lista original após as remoções, nada será impresso.
         */
        for (String x : result) {

            // Exibe cada elemento encontrado pelo filtro.
            System.out.println(x);

        } // Fim do terceiro for-each.

        // Imprime uma linha separadora.
        System.out.println("--------------------------");

        /*
         * PESQUISANDO UM ELEMENTO COM findFirst().
         *
         * Aqui utilizamos novamente o recurso Stream.
         *
         * list.stream():
         * Cria um fluxo de dados com os elementos da lista original.
         *
         * .filter(x -> x.charAt(0) == 'J'):
         * Filtra os elementos, mantendo somente aqueles cuja
         * primeira letra seja J.
         *
         * .findFirst():
         * Retorna o primeiro elemento que atender à condição.
         *
         * .orElse(null):
         * Define o que acontecerá caso nenhum elemento seja encontrado.
         *
         * Se encontrar um elemento, retorna o próprio elemento.
         * Se não encontrar nenhum, retorna null.
         *
         * null significa ausência de valor, ou seja,
         * não foi encontrado nenhum resultado.
         *
         * O resultado final é armazenado na variável name,
         * que é do tipo String.
         *
         * IMPORTANTE:
         * Diferentemente do filter(), que pode retornar vários
         * elementos, findFirst() procura e retorna apenas o primeiro.
         */
        String name = list.stream()
                .filter(x -> x.charAt(0) == 'J')
                .findFirst()
                .orElse(null);

        // Exibe o resultado da pesquisa armazenado na variável name.
        System.out.println(name);

    } // Fim do método main.

} // Fim da classe Program.
