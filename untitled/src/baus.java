import java.util.Random;
import java.util.ArrayList;
public class baus {
    private String tipo;
    private String raridade;
    private int chanceDeAbrir = 50;
    private Random probabilidade = new Random();

    public baus(String raridade, String tipo, double chanceDeAbrir ){

        this.tipo = tipo;
        this.raridade = raridade;
    }

    public String getraridade() {
        return raridade ;
    }

    public String getTipo() {
        return tipo;
    }

    public boolean AbrirBau() {
        int sorteio = probabilidade.nextInt(100);
        return sorteio < chanceDeAbrir;
       }
 






    }


