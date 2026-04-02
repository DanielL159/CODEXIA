import java.util.Scanner;

public class Loop {
    private static int repeticoes = 0;
    public static void iniciar(Jogador jogador, Scanner sc) {
        repeticoes++;

        System.out.println("\nVocê entra em um corredor escuro...");
        System.out.println("Você anda... anda...");
        System.out.println("E percebe algo estranho...");
        System.out.println("Você já esteve aqui antes.\n");
        if (repeticoes > 1) {
            System.out.println("\nVocê tem a sensação de já ter feito isso antes...");
        }


        boolean saiu = false;

        while (!saiu && jogador.estaVivo()) {

            System.out.println("O que você faz?");
            System.out.println("1 - Continuar andando");
            System.out.println("2 - Voltar");
            System.out.println("3 - Observar o ambiente");

            int escolha = sc.nextInt();

            switch (escolha) {

                case 1:
                    System.out.println("\nVocê continua andando...");
                    System.out.println("Mas tudo parece igual.");
                    jogador.receberDano(5);
                    break;

                case 2:
                    System.out.println("\nVocê tenta voltar...");
                    System.out.println("Mas acaba no mesmo lugar.");
                    jogador.receberDano(5);
                    break;

                case 3:
                    System.out.println("\nVocê para e observa com atenção");
                    System.out.println("Percebe padrões nas paredes");
                    System.out.println("Você percebe uma inconsistência no fluxo... algo não está sendo finalizado!\n");

                    System.out.println("O que você faz?");
                    System.out.println("1 - Ignorar e seguir");
                    System.out.println("2 - Corrigir o erro");

                    int escolha2 = sc.nextInt();

                    if (escolha2 == 2) {
                        System.out.println("\nVocê identificou uma mensagem na parede...");
                        System.out.println("Os símbolos começam a brilhar...");
                        System.out.println("Você tenta interpretar...\n");

                        System.out.println("A condição de parada só será ativada com a escolha correta...\n");

                        System.out.println("01000011 01101111 01101101 01101111 00100000 01100101 01110110 01101001 01110100 01100001 01110010 00100000 01110101 01101101 00100000 01101100 01101111 01101111 01110000 00100000 01101001 01101110 01100110 01101001 01101110 01101001 01110100 01101111 00111111 ");
                        System.out.println("1 - 01001110 11100011 01101111 00100000 01110101 01110011 01100001 01110010 00100000 01101100 01101111 01101111 01110000 ");
                        System.out.println("2 - 01000011 01110010 01101001 01100001 01110010 00100000 01100011 01101111 01101110 01100100 01101001 11100111 11100011 01101111 00100000 01100100 01100101 00100000 01110000 01100001 01110010 01100001 01100100 01100001 ");
                        System.out.println("3 - 01010010 01100101 01101001 01101110 01101001 01100011 01101001 01100001 01110010 00100000 01101111 00100000 01110000 01110010 01101111 01100111 01110010 01100001 01101101 01100001 ");

                        int r1 = sc.nextInt();

                        if (r1 == 2) {
                            System.out.println("\nVocê finalmente entendeu o padrão" + "\nO ambiente ao seu redor começa a se desfazer");
                            System.out.println("\nVocê finalmente entendeu o padrão");
                            System.out.println("Não era sobre andar ou voltar" + "\nEra sobre encontrar a condição de saída.");
                            System.out.println("Era sobre encontrar a condição de saída.");
                            System.out.println("\nO LOOP FOI QUEBRADO!");
                            saiu = true;
                        } else {
                            System.out.println("\nA interpretação falhou...");
                            System.out.println("O ciclo continua...");
                            jogador.receberDano(10);
                        }
                    } else {
                        System.out.println("\nVocê ignorou o erro.");
                        System.out.println("E o ciclo continua.");
                        jogador.receberDano(10);
                    }
                    break;

                default:
                    System.out.println("\nVocê hesita.");
                    System.out.println("E o tempo passa.");
                    jogador.receberDano(5);
            }
        }

        if (jogador.estaVivo()) {
            System.out.println("\nVocê escapou do LOOP INFINITO!");
        } else {
            System.out.println("\nVocê ficou preso no loop para sempre...");
        }
    }

}
