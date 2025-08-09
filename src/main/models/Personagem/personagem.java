package main.models.Personagem;

public class personagem {

    private String nomePersonagem;
    private String classe;
    private int vida;
    private int ataque;
    private int defesa;
   
   
   
   // Constructor serve pra criar personagens mais pra frente 
    public personagem(String nomePersonagem, String classe, int vida, int ataque, int defesa) {
        this.nomePersonagem = nomePersonagem;

        this.classe = classe;

        this.vida = vida;

        this.ataque = ataque;

        this.defesa = defesa;
    }

    // Método para receber dano levando defesa em conta
    public void receberDano(int dano) {

        int danoFinal = dano - this.defesa;

        if (danoFinal < 0) danoFinal = 0; // evita que a defesa cure

        this.vida -= danoFinal;
        
        if (this.vida < 0) this.vida = 0;
    }
    public int atacar(){
        
        return this.ataque;
    }

    public boolean vivo(){
       return this.vida > 0;
    }

    public boolean morto(){
        return this.vida <= 0;
     }

     public int getDefesa(){
        return this.defesa;
             }
        
            


    

    
}
