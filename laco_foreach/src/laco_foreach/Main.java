package laco_foreach;
	public class Main {
		public static void main(String[] args) {

        /* Cria um vetor (array) do tipo String chamado "vect".
        O vetor recebe três elementos (nomes):
        posição 0 = "Maria"
        posição 1 = "Bob"
        posição 2 = "Alex"
        
        Os índices de um vetor em Java começam sempre em zero. */
		String[] vect = new String[] {"Maria", "Bob", "Alex"};
        // -------------------------------------------------\\
        // PRIMEIRA ESTRUTURA DE REPETIÇÃO: FOR TRADICIONAL \\
        // -------------------------------------------------\\

        /* O for tradicional é utilizado para percorrer o vetor
        utilizando uma variável de controle (neste caso, "i").
        
        int i = 0: inicializa a variável de controle com zero.
        i < vect.length: verifica se o índice é menor que
        o tamanho do vetor. vect.length retorna 3.
        i++: incrementa o valor de i em uma unidade a cada volta.
        
        O laço será executado enquanto a condição for verdadeira. */
        for (int i = 0; i < vect.length; i++) {

            /* Exibe no console o elemento do vetor correspondente
            ao índice atual.
            
            Na primeira repetição: vect[0] = Maria
            Na segunda repetição: vect[1] = Bob
            Na terceira repetição: vect[2] = Alex */
            System.out.println(vect[i]);

        }

        System.out.println("----------");

        // -----------------------------------------------\\
        // SEGUNDA ESTRUTURA DE REPETIÇÃO: FOR-EACH		  \\
        // -----------------------------------------------\\

        /* O for-each é uma forma simplificada de percorrer
        todos os elementos de um vetor ou de uma coleção.
        
        String obj: declara uma variável chamada "obj",
        do tipo String, que receberá um elemento do vetor
        a cada repetição.
        
        vect: significa que estamos percorrendo os elementos
        existentes dentro do vetor chamado "vect".
        
        Diferentemente do for tradicional, não precisamos
        controlar o índice manualmente (i++).
        
        O Java percorre automaticamente todos os elementos,
        um por vez, até chegar ao último. */
        for (String obj : vect) {

            /* Exibe uma mensagem no console concatenada
            com o nome armazenado na variável "obj".
            
            Na primeira repetição:
            obj = "Maria"
            
            Na segunda repetição:
            obj = "Bob"
            
            Na terceira repetição:
            obj = "Alex"
            
            O operador + realiza a concatenação,
            ou seja, junta o texto com o conteúdo da variável. */
            System.out.println("Olá meu chapa, tudo bem? " + obj);

        }
    }
}