public class TestaVetorPolimorfico {
    public static void main (String[] args){
        Desenvolvedor[] devs = {
                new Junior("Marcos", "Java", 1.500f, "Roger"),
                new Pleno("Lucas", "Java", 3.000f, 8),
                new Senior("Roger", "Java", 9.000f, 30.000f),
                new Desenvolvedor("Suzam", "Java", 6.000f)
        };

        for (Desenvolvedor d : devs){
            d.codar();
            System.out.println(d.toString() + "Bônus: " + d.calcularBonus());
        }
    }
}
