public class Main {
    public static void main(String[] args) {
        Carro miata = new Carro();
        miata.abrirPortaMalas();
        miata.fecharPortaMalas();
        miata.ligarVeiculo();
        miata.desligarVeiculo();

        Moto XRL8 = new Moto();
        XRL8.ligarVeiculo();
        XRL8.desligarVeiculo();
    }


}
