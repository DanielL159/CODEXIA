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
        System.out.println("Meus parabens pela sua primeira vitoria.\n" +"Como recompensa o inimigo dropa um item que parece um ponto final.");
        System.out.println("Guarde muito bem esse item ele sera importaente mais a frente");
        principal.guardarItem("Ponto (.)");

        Loop.iniciar(principal,sc);

        System.out.println("Voce continua sua jornada e derrepente um bug gigante aparece");
        System.out.println("O que você fará?");
        System.out.println("1 - Lutar\n2 - Fugir");

        escolha = sc.nextInt();

        if (escolha == 2) {
            System.out.println("\nVocê tenta fugir...");
            System.out.println("Mas ninguem consegue fugir de um bug pequeno quem dira de um grande.");
        } else if (escolha != 1) {
            System.out.println("\nVocê hesitou...");
            System.out.println("Agora não há escolha além de lutar!");
        }

        Inimigo oGrande_Bug = new Inimigo("Bug",140, 18,8);
        Combate.iniciar(principal,bug);
        if (!principal.estaVivo()) {
            System.out.println("\nVocê foi derrotado logo no início da jornada.");
            return;
        }
        System.out.println("Meus parabens pela sua primeira vitoria.\n" +"Como recompensa o inimigo dropa um item que parece um ponto final.");
        System.out.println("Guarde muito bem esse item ele sera importaente mais a frente");
        principal.guardarItem("Virgula (,)");

        Boss.iniciar(principal,sc);

        System.out.println("\nO silêncio toma conta da caverna" +"\nO código ao seu redor finalmente se organiza.\n");

        System.out.println("\nO caminho se abre"+"\nMas antes de sair, algo fica em sua mente.\n");

        System.out.println("Nem todo erro é o fim.");
        System.out.println("Nem todo loop é prisão.");
        System.out.println("E nem toda repetição é em vão.\n");

        System.out.println("Na jornada...");
        System.out.println("Nem toda vírgula é pausa.");
        System.out.println("E nem todo ponto é final.\n");

        System.out.println("Às vezes, é preciso continuar em meio aos desafios e bugs da jornada ate quando tudo para ser repetitivo e não parece ter final.");
        System.out.println("Até encontrar o momento certo de encerrar.\n");

        System.out.println("E quando você entende isso.");
        System.out.println("Você não apenas escreve código.");
        System.out.println("Você evolui.\n");


        System.out.println("Parabéns, " + principal.getNome() + ".");
        System.out.println("Agora você é um " + principal.getCategoria() + ".\n");

        System.out.println("\n> SYSTEM.OUT.PRINTLN(\"READY FOR NEXT CHALLENGE...\");");

    }
}