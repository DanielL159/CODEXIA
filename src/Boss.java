import java.util.Scanner;

public class Boss {

        public static void iniciar(Jogador jogador, Scanner sc) {

            System.out.println("\nVocê chega na última sala da caverna...");
            System.out.println("O código ao seu redor está corrompido...");
            System.out.println("Nada faz sentido...\n");

            System.out.println("Uma entidade surge...");
            System.out.println("O GUARDIÃO DO FIM aparece!\n");

            Inimigo boss = new Inimigo("Guardião do Fim", 250, 20, 10);

            boolean derrotado = false;

            while (jogador.estaVivo() && !derrotado) {

                System.out.println("\n=== SEU TURNO ===");
                System.out.println("1 - Atacar");
                System.out.println("2 - Defender");
                System.out.println("3 - Usar Item");
                System.out.println("4 - Observar");

                int escolha = sc.nextInt();

                switch (escolha) {

                    case 1:
                        jogador.atacar(boss);

                        // Boss não morre normalmente
                        if (!boss.estaVivo()) {
                            System.out.println("\nO corpo do inimigo se reconstrói...");
                            System.out.println("Algo está errado... ele não pode ser derrotado assim!");
                            boss = new Inimigo("Guardião do Fim", 200, 20, 10);
                        }
                        break;

                    case 2:
                        jogador.defender();
                        break;

                    case 3:
                        System.out.println("\nO que deseja fazer?");
                        System.out.println("1 - Usar Ponto (.)");
                        System.out.println("2 - Usar Vírgula (,)");
                        System.out.println("3 - Combinar itens");

                        int item = sc.nextInt();

                        if (item == 3) {

                            if (jogador.temItem("Ponto (.)") && jogador.temItem("Virgula (,)")) {

                                System.out.println("\nVocê junta os itens...");
                                System.out.println("Algo começa a acontecer...\n");

                                System.out.println("VOCÊ CRIOU: PONTO E VÍRGULA (;)\n");

                                System.out.println("O código ao redor começa a se organizar...");
                                System.out.println("O Guardião perde sua forma...\n");

                                System.out.println("VOCÊ FINALIZOU O CÓDIGO!");
                                System.out.println("O GUARDIÃO FOI DERROTADO!\n");

                                derrotado = true;

                            } else {
                                System.out.println("Você não possui os itens necessários!");
                            }

                        } else {
                            System.out.println("Nada acontece...");
                        }
                        break;

                    case 4:
                        System.out.println("\nVocê observa o inimigo...");
                        System.out.println("Ele parece instável...");
                        System.out.println("Como se algo estivesse faltando no final;\n");
                        break;

                    default:
                        System.out.println("Você hesita.");
                }

                // TURNO DO BOSS
                if (!derrotado) {
                    System.out.println("\n=== TURNO DO GUARDIÃO ===");
                    boss.atacar(jogador);
                }
            }

            if (jogador.estaVivo()) {
                System.out.println("\nParabéns, " + jogador.getNome() + "!");
                System.out.println("Você não é mais um " + jogador.getCategoria());
                System.out.println("Você aprendeu a finalizar o código.\n");
                jogador.ganharExperiencia(100);
            } else {
                System.out.println("\nVocê falhou em concluir o código...");
            }
        }
    }
}
