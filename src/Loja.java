import java.util.Scanner;

public class Loja {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Produto[] carrinho = new Produto[100];
        int contador = 0;
        boolean executando = true;

        System.out.println("Bem vindo a loja");

        while (executando){
            System.out.println("Escolha um produtor: ");
            System.out.println("1- Televisão");
            System.out.println("2- Radio");
            System.out.println("3- Videogame");
            System.out.println("4- Tablet");
            System.out.println("5- Celular");
            System.out.println("6- Finalizar compra");

            int opcao = sc.nextInt();

            switch (opcao){
                case 1:
                    carrinho[contador++] = new Televisao();
                    System.out.println("Televisao adicionada");
                    break;

                case 2:
                    carrinho[contador++] = new Radio();
                    System.out.println("Radio adicionado");
                    break;

                case 3:
                    carrinho[contador++] = new Videogame();
                    System.out.println("Videogame adicionado");
                    break;

                case 4:
                    carrinho[contador++] = new Tablet();
                    System.out.println("Tablet adicionado");
                    break;

                case 5:
                    carrinho[contador++] = new Celular();
                    System.out.println("Celular adicionado");
                    break;

                case 6:
                    executando = false;
                    break;

                default:
                    System.out.println("Opção invalida!");
            }
        }

        //Finalização da compra
        double total = 0;

        System.out.println("Resumo da compra");

        for (int i = 0; i < contador; i++){
            System.out.println(carrinho[i].getNome() + " - R$ " + carrinho[i].getPreco());
            total += carrinho[i].getPreco();
        }

        System.out.println("Total da Compra R$: " + total);
        sc.close();
    }
}
