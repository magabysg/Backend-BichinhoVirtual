public class Bichinho {

    private String nome;
    private double fome;
    private double energia;
    private String humor;

    public Bichinho() {
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getFome() {
        return fome;
    }
    public void setFome(double fome) {
        if (fome >= 0 && fome <= 50){
            IO.println("Faminto!!! Alimente seu bichinho para ele ficar feliz!!");
        } else {
            IO.println("Seu bichinho esta saciado!!");
            this.fome = fome;
        }
    }

    public double getEnergia() {
        return energia;
    }
    public void setEnergia(double energia) {
        if (energia >= 0 && energia <= 50){
            IO.println("Esgotado! Hora de descançar!!");
        }else {
            IO.println("Vamos brincar!!");
            this.energia = energia;
        }
    }

    public String getHumor() {
        return humor;
    }
    public void setHumor(String humor) {
        if (fome >= 0 && energia >= 0 && fome <= 50 && energia <= 50){
            IO.println("Estou feliz!!");
        }else{
            IO.println("");
            this.humor = humor;
    }
    }

    public Bichinho(String nome, double fome, double energia, String humor) {
        this.nome = nome;
        this.fome = fome;
        this.energia = energia;
        this.humor = humor;
    }
}
