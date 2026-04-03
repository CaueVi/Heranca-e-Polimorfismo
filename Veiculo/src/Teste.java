public class Teste {
    public static void exibirDados(Veiculo camaleao){
        camaleao.mover();
        camaleao.abastecer();
        System.out.println(camaleao.toString());
    }

    public static void main (String[] args){
        Aviao aviao = new Aviao("Lockheed", "SR-71 Blackbird", 3.529f, 25.000f);
        exibirDados(aviao);

        CarroEletrico byd = new CarroEletrico("BYD", "Yangwang U9 Xtreme", 80f, 50);
        exibirDados(byd);
    }
}
