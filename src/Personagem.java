import java.util.Random;

public abstract class Personagem {
    protected String nome;
    protected int vida;
    protected int ataque;
    protected int defesa;
    private static Random rand = new Random();
    public Personagem (String nome,int vida,int ataque,int defesa){
        this.nome = nome;
        this.vida = vida;
        this.ataque = ataque;
        this.defesa = defesa;
    }

    public void atacar(Personagem inimigo) {
        if (rand.nextInt(5) == 0) {
            System.out.println(nome + " errou o ataque!");
            return;
        }
        int dado = rand.nextInt(5) + 1;
        int dano = ataque + dado ;
        System.out.println("O bonus de dano e: " + dado);
        System.out.println(nome + " atacou");
        inimigo.receberDano(dano);
    }

    public void receberDano(int dano) {
        int danoFinal = dano - defesa;

        if (danoFinal < 0){
            danoFinal = 0;
        }

        vida -= danoFinal;
        if (vida < 0) {
            vida = 0;
        }
        System.out.println(nome + " recebeu " + danoFinal + " de dano!");
        System.out.println("Vida restante: " + vida);
    }
    public boolean estaVivo() {
        return vida > 0;
    }

    public String getNome() {
        return nome;
    }
}
