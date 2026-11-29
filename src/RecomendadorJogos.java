// PASSO 1 - o coração do programa.

import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Comparator;

public class RecomendadorJogos {

    public static void main (String[] args) {
        List<Jogo> catalogo = CatalogoJogos.listarJogos();
        Scanner scanner;
        
        System.out.println("=== Bem vindo ao GameFinder ===");

        // Bloco das perguntas.
        scanner = new Scanner(System.in);
        
        // Pergunta 1
        System.out.println("Qual o seu gênero favorito? (Açâo, Tiro, RPG, Sobrevivencia, Estrategia, Simulaçâo, Puzzle)");
        String genero = scanner.nextLine().trim();
        
        // Pergunta 2
        System.out.println("Quanto tempo você tem para jogar? (Curto, Médio, Longo)");
        String tempo = scanner.nextLine().trim();
        
        // Pergunta 3
        System.out.println("Qual nível de dificuldade você prefere? (Fácil, Média, Difícil)");
        String dificuldade = scanner.nextLine().trim();
        
        // Pergunta 4
        System.out.println("Qual ritmo de jogo você prefere? (Lento, Moderado, Acelerado)");
        String ritmo = scanner.nextLine().trim();
        
        // Pergunta 5
        System.out.println("Qual modo de jogo você prefere? (Singleplayer, Multiplayer, Ambos)");
        String modoJogo = scanner.nextLine().trim();
        
        scanner.close();
        // Usamos .trim() para caso o úsuario digite espaço na resposta.

        Jogo melhorJogo = null;
        double maiorPontuacao = -1.0;

            // Bloco do for-each.
            for (Jogo jogo : catalogo) {
            double pontuacao = 0.0;

                if (jogo.getGenero().equalsIgnoreCase(genero)) {
                    pontuacao += 3.0;
                }

                if (jogo.getTempo().equalsIgnoreCase(tempo)) {
                    pontuacao += 2.0;
                }

                if (jogo.getDificuldade().equalsIgnoreCase(dificuldade)) {
                    pontuacao += 2.0;
                }

                if (jogo.getRitmo().equalsIgnoreCase(ritmo)) {
                    pontuacao += 1.5;
                }

                if (jogo.getModoJogo().equalsIgnoreCase(modoJogo)) {
                    pontuacao += 3.0;
                }

                pontuacao += jogo.getNota() * 0.3;

                if (pontuacao > maiorPontuacao) {
                maiorPontuacao = pontuacao;
                melhorJogo = jogo;
                }
                /* O que caracteriza um laço for-each em Java é: Dois pontos (:) separando item e coleção: ele lê para cada Jogo jogo dentro de catalogo.   
                Sem variável de índice (i) nem condição de parada (i < tamanho): o próprio Java controla o início, o avanço e o fim da lista. 
                Acesso direto ao elemento: a variável jogo já entrega o objeto pronto a cada volta, sem precisar chamar catalogo.get(i).
                Foco em percorrer a coleção inteira: ele é ideal quando você quer visitar todos os itens do começo ao fim, sem alterar a estrutura da lista no meio do caminho nem depender da posição numérica de cada item. */
            }
            
            //
            if (melhorJogo != null) {

            System.out.println("\n=== Jogo Recomendado ===");

            System.out.println("Nome: " + melhorJogo.getNome());

            System.out.println("Género: " + melhorJogo.getGenero() + " | Nota: " + melhorJogo.getNota());

            System.out.println("Tempo: " + melhorJogo.getTempo() + " | Dificuldade: " + melhorJogo.getDificuldade());

            System.out.println("Ritmo: " + melhorJogo.getRitmo() + " | Modo: " + melhorJogo.getModoJogo());

            System.out.println("Descrição: " + melhorJogo.getDescricao());

            System.out.printf("Pontuação final: %.2f%n", maiorPontuacao);

            }
        }
}