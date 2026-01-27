public class Comprador {
    public static void main(String[] args) throws Exception {
        
       Carro meuCarro = new Carro();
        System.out.println("O carro é usado? " + meuCarro.usado);
        System.out.println("Marca: " + meuCarro.marca);
        System.out.println("Modelo: " + meuCarro.modelo);
        System.out.println("Ano: " + meuCarro.ano);

        meuCarro.ano = 2022;

        System.out.println("Carro Atual: " + meuCarro.modelo);

    }
}