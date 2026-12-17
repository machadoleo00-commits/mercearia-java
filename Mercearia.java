import java.util.Scanner;

public class Mercearia {
    public static void main(String[] args) {
        String [] itens = {"Arroz", "Feijao", "Macarrao", "Leite", "Cafe", "Acucar", "Oleo", "Ovos", "Pao", "Banana"};
        float [] precos = {6.50f, 8.90f, 4.25f, 5.49f, 18.90f, 4.80f, 7.99f, 12.00f, 9.50f, 5.75f};
        
        Scanner leitor = new Scanner(System.in);

        
        while (true) {
            System.out.println("Digite 'iniciar' para ver a lista de itens ou 'sair' para encerrar o programa.");
            String resposta = leitor.nextLine();
            if (resposta.equalsIgnoreCase("sair")) {
                break;
            }
            else if (resposta.equalsIgnoreCase("iniciar")) {
                float total = 0;
                for (int i = 0; i < itens.length; i++) {
                        System.out.println(itens[i] + " - R$" + precos[i]);
                }
                while (true){
                    System.out.println("Digite 'complete' para encerrar a lista de itens ou o nome do item para adiciona-lo ao carrinho.");
                    resposta = leitor.nextLine();
                    if (resposta.equalsIgnoreCase("complete")) {
                        System.out.printf("Total da compra: R$%.2f%n", total);
                        break;
                            
                    }
                    
                    int posicao = -1;
                    for (int i = 0; i < itens.length; i++) {
                        if (resposta.equalsIgnoreCase(itens[i])) {
                            posicao = i;
                            break;
                        }
                    }
                    
                    if (posicao != -1) {
                        int quantidade;
                        float subtotal;
                        System.out.println("Digite a quantidade desejada do item " + itens[posicao] + ":");
                        try {
                            quantidade = Integer.parseInt(leitor.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Quantidade inválida. Por favor, digite um número inteiro.");
                            continue;
                        }
                        subtotal = precos[posicao] * quantidade;
                        total += subtotal;
                        System.out.println("Item adicionado ao carrinho: "+ quantidade + " " + itens[posicao] + " - R$" + subtotal);
                    } else {
                        System.out.println("Item não encontrado na lista.");
                    }

                    

            }
        }
    }
    
}
}