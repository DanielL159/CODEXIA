import java.util.Scanner;

public class Combate {
    public static void iniciar(Jogador jogador, Inimigo inimigo) {
        Scanner sc = new Scanner(System.in);

        while (jogador.estaVivo() && inimigo.estaVivo()) {
            System.out.println("A luta inicia o que vc fara ?");
            System.out.println("\n1 - Atacar");
            System.out.println("2 - Defender");

            int escolha = sc.nextInt();

            if (escolha == 1) {
                jogador.atacar(inimigo);
            } else if (escolha == 2) {
                jogador.defender();
            }else{
                System.out.println("Escolha invalida. Nenhuma ação realizada no turno!!");
            }

            if (inimigo.estaVivo()) {
                inimigo.atacar(jogador);
            }
        }

        if (jogador.estaVivo()) {
            System.out.println("✅ Você venceu!");
            jogador.ganharExperiencia(50);
        } else {
            System.out.println("💀 Você perdeu...");
        }
    }
}
