public class Senior extends Desenvolvedor{
    private float verba;

    public Senior(){
        super();
    }

    public Senior(String nome, String linguagem, float salario, float verba) {
        super(nome, linguagem, salario);
        this.verba = verba;
    }

    @Override
    public void codar(){
        System.out.println("Sênior define a arquitetura e lidera pessoas");
    }

    @Override
    public float calcularBonus(){
        return this.salario * 0.30f;
    }

    @Override
    public String toString() {
        return "Senior{" +
                "verba=" + verba +
                ", nome='" + nome + '\'' +
                ", linguagem='" + linguagem + '\'' +
                ", salario=" + salario +
                '}';
    }


}
