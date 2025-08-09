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

        int dadop1 = random.nextInt(20);
        int dadop2 = random.nextInt(20);
        if(dadop1 > dadop2 ){
            System.out.println("Jogador 1 joga primeiro");
           
        } else  {System.out.println("Jogador 2 joga primeiro");}
        
    }

    public void fase2(){


    }
    
}
