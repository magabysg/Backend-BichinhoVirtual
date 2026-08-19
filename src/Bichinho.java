public class Bichinho {

    private String nome;
    private int fome;
    private int energia;
    private String humor;

    public Bichinho(String nome) {
        this.nome = nome;
        fome = 50;
        energia = 50;
        humor = "Normal";
    }

    public Bichinho(String nome, int fome, int energia, String humor) {
        this.nome = nome;
        this.fome = fome;
        this.energia = energia;
        this.humor = humor;
    }

    public String getNome() {
        return nome;
    }

    public int getFome() {
        return fome;
    }

    public int getEnergia() {
        return energia;
    }

    public String getHumor() {
        int i = energia - fome;
        if (i > 75) {
            return humor = "Muito feliz!!";
        } else if (i > 50) {
            return humor = "Feliz!";
        } else if (i >= 0) {
            return humor = "Normal.";
        } else if (i >= -30) {
            return humor = "Cansado!";
        }else {
            return humor = "Triste. ):";
        }
    }


    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setFome(int fome) {
        if (fome >= 0 && fome <= 100) {
            this.fome = fome;
        }else{
            IO.println("Digite um valor válido!");
        }
    }

    public void setEnergia(int energia) {
        if (energia >= 0 && energia <= 100){
            this.energia = energia;
    }else{
            IO.println("Digite um valor válido!");
        }
    }

    public void setHumor(String humor) {
        this.humor = humor;
    }
}
