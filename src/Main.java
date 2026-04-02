import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // INICIO DA HISTORIA
        System.out.println("Bem vindo Dev Junior a terra de CODEXIA\n" + "Vejo que esta em busca de melhorar como Dev");
        System.out.println("Mas antes de iniciarmos nossa jornada me diga seu: ");
        String nome = sc.nextLine();
        while (nome == ""){
            System.out.println("Por favor aventureiro, digite um nome:");
            nome = sc.nextLine();
        }
        Jogador principal = new Jogador(nome);

        System.out.println("\nMuito bem, " + nome + "...");
        System.out.println("Seu desafio começa agora.");
        System.out.println("Para evoluir como desenvolvedor, você deve atravessar a caverna de STACK OVERFLOW.");
        System.out.println("Um lugar onde erros simples se tornam grandes problemas.\n");

        System.out.println("Você está diante do portão da caverna...");
        System.out.println("Deseja entrar?");
        System.out.println("1 - SIM\n2 - NÃO");
        int escolha = sc.nextInt();

        if (escolha != 1) {
            System.out.println("\nVocê decidiu não enfrentar os desafios...");
            System.out.println("E continuará sendo apenas um Dev Junior.");
            return;
        }

        System.out.println("\nVocê entra na caverna...");
        System.out.println("O ambiente é escuro e silencioso.\n");
        System.out.println("Voce observa que a caverna para um codigo de dificl entendimento");


        System.out.println("Repentinamente, algo surge das sombras...");
        System.out.println("Um BUG apareceu!");
        System.out.println("Erros pequenos,mas perigosos.\n");

        System.out.println("O que você fará?");
        System.out.println("1 - Lutar\n2 - Fugir");

        escolha = sc.nextInt();

        if (escolha == 2) {
            System.out.println("\nVocê tenta fugir...");
            System.out.println("Mas ninguem consegue fugir de um bug.");
        } else if (escolha != 1) {
            System.out.println("\nVocê hesitou...");
            System.out.println("Agora não há escolha além de lutar!");
        }

        Inimigo bug = new Inimigo("Bug",120, 17,6);
        Combate.iniciar(principal,bug);

        if (!principal.estaVivo()) {
            System.out.println("\nVocê foi derrotado logo no início da jornada.");
            return;
        }

        Loop.iniciar(principal,sc);


            // SEGUNDO INIMGIO (LOOP INFINITO)
            // TERCEIRO INIMIGO (BUG)
            // CHEFÃO (PONTO E VIRGULA)

        System.out.println("Ate a proxima " + principal.getNome() +"\nO grade "+ principal.getCategoria());



    }
}