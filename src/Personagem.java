import java.util.Random;

public abstract class Personagem {
    protected String nome;
    protected int vida;
    protected int ataque;
    protected int defesa;
    private static Random rand = new Random();
    protected boolean defendendo;
    public Personagem (String nome,int vida,int ataque,int defesa){
        this.nome = nome;
        this.vida = vida;
        this.ataque = ataque;
        this.defesa = defesa;
        defendendo = false;
    }

    public void atacar(Personagem inimigo) {
        if (rand.nextInt(5) == 0) {
            System.out.println(nome + " errou o ataque!");
            return;
        }
        System.out.println(nome + " atacou");

        int dado = rand.nextInt(5) + 1;
        System.out.println("Bônus de dano:  " + dado);

        int dano = ataque + dado ;

        // CRÍTICO (10% de chance)
        if (rand.nextInt(10) == 0) {
            dano *= 2;
            System.out.println("🔥 ATAQUE CRÍTICO! (DANO TOTAL DUPLICADO)");
        }

        inimigo.receberDano(dano);
    }

    public void defender(){
        defendendo = true;
        System.out.println("Voce esta defendendo!!");
    }

    public void receberDano(int dano) {
        int defesaAtual = defesa;

        if (defendendo) {
            defesaAtual *= 2; // dobra defesa
            System.out.println(nome + " reduziu o dano com defesa!");
        }

        int danoFinal = dano - defesaAtual;

        if (danoFinal < 0) {
            danoFinal = 0;
        }

        vida -= danoFinal;

        if (vida < 0) {
            vida = 0;
        }

        System.out.println(nome + " recebeu " + danoFinal + " de dano!");
        System.out.println("Vida restante de " + nome +": "+ vida);

        defendendo = false; // defesa dura só 1 turno
    }
    public boolean estaVivo() {
        return vida > 0;
    }

    public String getNome() {
        return nome;
    }
}
