// PASSO 1 - o coração do programa.

import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Comparator;

public class RecomendadorJogos {

    public static void main (String[] args) {
        List<Jogo> catalogo = CatalogoJogos.listarJogos(); // Aqui é onde chamamos o catálogo.
        Scanner scanner;
        
        System.out.println("                      === Bem vindo ao GameFinder ===");
        System.out.println("\nResponda à 5 perguntas rápidas para podermos recomendar os melhores jogos para você");

        // Bloco das perguntas.
        scanner = new Scanner(System.in);
        
        // Pergunta 1
        System.out.println("\nQual o seu gênero favorito? (Açâo, Tiro, RPG, Sobrevivencia, Estrategia, Simulaçâo, Puzzle)");
        String genero = scanner.nextLine().trim();
        
        // Pergunta 2
        System.out.println("\nQuanto tempo você tem para jogar? (Curto, Médio, Longo)");
        String tempo = scanner.nextLine().trim();
        
        // Pergunta 3
        System.out.println("\nQual nível de dificuldade você prefere? (Fácil, Média, Difícil)");
        String dificuldade = scanner.nextLine().trim();
        
        // Pergunta 4
        System.out.println("\nQual ritmo de jogo você prefere? (Lento, Moderado, Acelerado)");
        String ritmo = scanner.nextLine().trim();
        
        // Pergunta 5
        System.out.println("\nQual modo de jogo você prefere? (Singleplayer, Multiplayer, Ambos)");
        String modoJogo = scanner.nextLine().trim();
        
        scanner.close();
        // Usamos .trim() para caso o usuário digite espaço antes ou depois da resposta.

        // Lista com todos os resultados para ordenar e pegar o Top 5.
        List<ResultadoJogo> resultados = new ArrayList<>();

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

                pontuacao += jogo.getNota() * 0.3; // Critério de desempate.

                resultados.add(new ResultadoJogo(jogo, pontuacao)); 
                double maiorPontuacao = pontuacao;
                Jogo melhorJogo = jogo;
                
                /* O que caracteriza um laço for-each em Java é: Dois pontos (:) separando item e coleção: ele lê para cada Jogo jogo dentro de catalogo.   
                Sem variável de índice (i) nem condição de parada (i < tamanho): o próprio Java controla o início, o avanço e o fim da lista. 
                Acesso direto ao elemento: a variável jogo já entrega o objeto pronto a cada volta, sem precisar chamar catalogo.get(i).
                Foco em percorrer a coleção inteira: ele é ideal quando você quer visitar todos os itens do começo ao fim, sem alterar a estrutura da lista no meio do caminho nem depender da posição numérica de cada item. */
            }

            // // Ordena os resultados da maior para a menor pontuação.
            resultados.sort(Comparator.comparingDouble((ResultadoJogo r) -> r.pontuacao).reversed());
                exibirTop5(resultados);
    }

        // Top 5
        static void exibirTop5(List<ResultadoJogo> resultados) {
            final double PONTUACAO_MAXIMA = 14.5;

            System.out.println("\n=== Top 5 Jogos Recomendados ===");
                int limite = Math.min(5, resultados.size());

                for (int i = 0; i < limite; i++) {
                    ResultadoJogo r = resultados.get(i);
                    Jogo j = r.jogo;

                    double compatibilidade = (r.pontuacao / PONTUACAO_MAXIMA) * 100.0;
                    compatibilidade = Math.min(100.0, Math.max(0.0, compatibilidade));

                    System.out.printf("%dº - %s (Compatibilidade: %.1f%% | Nota: %.1f)%n",
                        i + 1, j.getNome(), compatibilidade, j.getNota());
                    System.out.println("    Gênero: " + j.getGenero() + " | Tempo: " + j.getTempo()
                         + " | Dificuldade: " + j.getDificuldade() + " | Ritmo: " + j.getRitmo()
                        + " | Modo: " + j.getModoJogo());
                    System.out.println("    Descrição: " + j.getDescricao());
                    System.out.println();
                }
        }

            // Estrutura auxiliar para guardar o jogo e sua pontuação.
            static class ResultadoJogo {
                Jogo jogo;
                double pontuacao;

                ResultadoJogo(Jogo jogo, double pontuacao) {
                    this.jogo = jogo;
                    this.pontuacao = pontuacao;
                }

            }
   
}