package pensionato;

import java.util.Locale;
import java.util.Scanner;
import entities.Rent;

public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        /* Cria um vetor de 10 posições do tipo Rent.
        Cada posição representa um quarto do pensionato.
        Inicialmente, todas as posições possuem valor null,
        indicando que nenhum quarto está ocupado.*/
        Rent[] vect = new Rent[10];

        /* Solicita ao usuário a quantidade de quartos
        que serão ocupados. */
        System.out.println("Quantos quartos serão ocupados?");

        /* nextInt() lê um número inteiro digitado pelo usuário.
         Esse número é armazenado na variável r. */
        int r = sc.nextInt();

        /* Estrutura de repetição FOR:
        Executa o bloco de código enquanto i for menor
        ou igual à quantidade de quartos informada.
        i++ incrementa o contador em 1 a cada repetição.
        Começamos em 1 para identificar os cadastros como
        Rent #1, Rent #2, Rent #3 etc. */
        for (int i = 1; i <= r; i++) {

            /* Imprime uma linha em branco para organizar
            visualmente as informações no console. */
            System.out.println();

            /* Mostra o número do cadastro atual.
            O operador + concatena (junta) textos e valores. */
            System.out.println("Rent #" + i + ":");

            // Solicita o nome da pessoa que irá alugar o quarto.
            System.out.println("Name");

            /* Consome a quebra de linha que ficou pendente
            após a leitura do número inteiro com nextInt().
            Isso evita que o próximo nextLine() leia
            apenas uma linha vazia. */
            sc.nextLine();

            /* nextLine() lê uma linha inteira digitada pelo usuário.
            Permite digitar nomes com espaços.
            O nome informado é armazenado na variável name. */
            String name = sc.nextLine();

            // Solicita o e-mail da pessoa.
            System.out.println("Email: ");

            /* next() lê uma sequência de caracteres até encontrar
            um espaço ou uma quebra de linha.
            O e-mail informado é armazenado em email. */
            String email = sc.next();

            // Solicita o número do quarto que será ocupado.
            System.out.print(" Room: ");

            /* nextInt() lê o número inteiro do quarto.
            Esse valor é armazenado em roomNumber. */
            int roomNumber = sc.nextInt();

            /* Cria um objeto da classe Rent.
            O construtor recebe o nome e o e-mail da pessoa.
            Esses dados são utilizados para inicializar
            os atributos do objeto Rent. */
            Rent rent = new Rent(name, email);

            /* Armazena o objeto rent dentro do vetor vect,
            na posição correspondente ao número do quarto.
           
            Exemplo:
            Se roomNumber for 3, o objeto será armazenado
            em vect[3].
            
            Assim, cada posição do vetor representa um quarto,
            e o objeto Rent representa a pessoa que o alugou. */
            vect[roomNumber] = rent;
        }

        /* Imprime uma linha em branco para separar
        o cadastro da listagem dos quartos ocupados. */
        System.out.println();

        // Exibe o título da listagem final.
        System.out.println("Quartos Ocupados");

        /* Percorre todas as posições do vetor.
        i começa em 0, pois os vetores em Java começam
        sempre pelo índice 0.
        i < 10 garante que sejam verificadas as 10 posições.
        i++ avança para a próxima posição. */
        for (int i = 0; i < 10; i++) {

            /* Verifica se a posição atual do vetor possui
            algum objeto armazenado.
            
            null significa que não existe nenhum objeto
            naquela posição, ou seja, o quarto está vazio.
            
            != significa "diferente de". */
            if (vect[i] != null) {

                /* Exibe o número do quarto ocupado e os dados
                do objeto Rent armazenado naquela posição.
                
                vect[i] acessa o objeto que está naquela posição.
                O Java converte o objeto para String através
                do método toString(), caso ele esteja definido
                na classe Rent. */
                System.out.println("Quarto alugado nº " + i + ": " + vect[i]);
            }
        }


        sc.close();
    }
}