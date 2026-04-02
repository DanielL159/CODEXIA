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

        System.out.println("Muito bem vindo " + nome +" para melhorar como dev devemos passar pela caverna denominada Stack Overflow");
        System.out.println("Aonde nem tudo e o que parece, onde os maiores problemas sao os menores");
        System.out.println("Nos encontramos agora a frente do seu portao, deseja entrar? ");
        System.out.println("1 - SIM\n2 - NÃO");
        int escolha = sc.nextInt();
        while (escolha == 1){
            System.out.println("Agora entramos na caverna, e seguimos andando.");
            System.out.println("Um BUG aparece o que vc fara ?\n" + "1 - Lutar\n" + "2 - Fugir");
            escolha = sc.nextInt();

            while (escolha != 1 || escolha != 2){

                System.out.println("Rapido guerreiro faça sua escolha:");
            }
            if(escolha == 2){
                System.out.println("Voce tentou fugir, porem ninguem consegue fugir de um BUG depois que ele aparece");
            }


            // PRIMEIRO INIMIGO (BUG)
            // SEGUNDO INIMGIO (LOOP INFINITO)
            // TERCEIRO INIMIGO (BUG)
            // CHEFÃO (PONTO E VIRGULA)
        }
        System.out.println("Ate a proxima " + principal.getNome() +"\nO grade "+ principal.getCategoria());



    }
}