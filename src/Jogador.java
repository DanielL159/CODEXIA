import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Jogador extends Personagem{
    private List<String> bolsa = new ArrayList<>();
    private int nivel;
    private int experiencia;
    private String categoria;
    public Jogador(String nome) {
        super(nome, 100, 15,5);
        categoria = "Dev Junior";
        experiencia = 0;
        nivel = 1;
    }

    public void guardarItem(String item){

        bolsa.add(item);
    }
    public boolean temItem(String item){
        return bolsa.contains(item);
    }

    public void ganharExperiencia(int experiencia){
        this.experiencia += experiencia;
        if(experiencia >= 100){
            subirNivel();
            this.experiencia =0;
        }
    }

    private void subirNivel() {
        nivel++;
        vida += 20;
        ataque += 5;
        defesa += 3;
        if(nivel == 2){
            categoria = "Dev Plenor";
        }else{
            categoria = "Dev Senior";
        }
        System.out.println("🔥 Você subiu para o nível e categoria\n"+"Nivel:"+ nivel +" Categoria:"+categoria+ "!");

    }

    public String getCategoria() {
        return categoria;
    }
}
