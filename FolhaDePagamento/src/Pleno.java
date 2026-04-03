public class Pleno extends Desenvolvedor{
    private int EntProj;

    public Pleno(){
        super();
    }

    public Pleno(String nome, String linguagem, float salario, int entProj) {
        super(nome, linguagem, salario);
        EntProj = entProj;
    }

    @Override
    public void codar(){
        System.out.println("pleno codandoe fazendo code review");
    }

    @Override
    public float calcularBonus(){
        return this.salario * 0.15f;
    }

    @Override
    public String toString() {
        return "Pleno{" +
                "EntProj=" + EntProj +
                ", nome='" + nome + '\'' +
                ", linguagem='" + linguagem + '\'' +
                ", salario=" + salario +
                '}';
    }
}
