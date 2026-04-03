public class TestaDesenvolvedor {
public static void exibeDados(Desenvolvedor camaleao){
    camaleao.codar();
    System.out.println(camaleao.toString() + " Bônus" + camaleao.calcularBonus());
}

    public static void main (String[] args){

        Junior jr = new Junior("Beltrano", "Java", 4000, "Beltrano");
        exibeDados(jr);

        Pleno pl = new Pleno("Beltrano", "Java", 6000, 8);
        exibeDados(pl);

        Senior sr = new Senior("Ciclano", "Java", 9000, 30000);
        exibeDados(sr);
    }
}
