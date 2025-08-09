package main.models.batalha;

import java.util.Random;

public class batalha {
    private Personagem p1;
    private Personagem p2;
    private Personagem jogadorDaVez;
    private Personagem jogadorOponente;
    private Random random = new Random();
    

    public void fase1(){
        Random random = new Random();

        int dadop1 = random.nextInt(20); //escolhe um numero aleatorio tipo um dado
        int dadop2 = random.nextInt(20);
        if(dadop1 > dadop2 ){ jogadorDaVez = p1;
                                jogadorOponente = p2;
            System.out.println(p1.getNomePersonagem() + "Jogador 1 joga primeiro");
           
        } else  { jogadorDaVez = p2;
            jogadorOponente = p1;
            System.out.println(p2.getNomePersonagem() +"Jogador 2 joga primeiro");}
        
    }

    public void fase2(){
        if (!jogadorDaVez.vivo() || !jogadorOponente.vivo()) {
            System.out.println("O combate já acabou!");
            return;
        }

        int dano = jogadorDaVez.atacar();
        jogadorOponente.receberDano(dano);

        System.out.println(jogadorDaVez.getNomePersonagem() + "atacou");
        System.out.println(jogadorOponente.getNomePersonagem() + dano + "de dano");


    }

    public batalha(Personagem p1, Personagem p2) { //recebem os personagens 
        this.p1 = p1;
        this.p2 = p2;
    }
    
}
