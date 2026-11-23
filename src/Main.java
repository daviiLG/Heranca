import main.model.personagem.Personagem;
import main.model.personagem.concreto.Guerreira;

public class Main {
    public static void main(String[] args) {

        Guerreira guerreira = new Guerreira("Madalena");

        guerreira.receberDano(20);
        guerreira.defender();

        if(guerreira.defender()){
            System.out.println(guerreira.getNome() + " defende!");
        }else{
            System.out.println("O escudo de " + guerreira.getNome() + " quebrou, nao é mais possivel defender!");
        }

        System.out.println("Vida de " + guerreira.getNome() + ": " + guerreira.getVida());
        }
    }