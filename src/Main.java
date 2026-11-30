import main.model.personagem.Personagem;
import main.model.personagem.concreto.Arqueiro;
import main.model.personagem.concreto.Curandeira;
import main.model.personagem.concreto.Guerreira;
import main.model.personagem.concreto.Mago;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Personagem> equipe = List.of(
                new Arqueiro("Roberto"),
                new Mago("Sung Jin Woo"),
                new Curandeira("Aqua"),
                new Guerreira("Madalena")
        );

        for (Personagem p : equipe){
            p.atacar();
        }


//        Guerreira guerreira = new Guerreira("Madalena");
//
//        guerreira.receberDano(20);
//        guerreira.defender();
//
//        if(guerreira.defender()){
//            System.out.println(guerreira.getNome() + " defende!");
//        }else{
//            System.out.println("O escudo de " + guerreira.getNome() + " quebrou, nao é mais possivel defender!");
//        }
//
//        System.out.println("Vida de " + guerreira.getNome() + ": " + guerreira.getVida());
        }
    }