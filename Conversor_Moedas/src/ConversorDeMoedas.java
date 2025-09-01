import java.util.Scanner;

public class ConversorDeMoedas {

    String nomeMoedaOrigem;
    String nomeMoedaDestino;
    Double valorDaCotacao;
    Double valorDeConversao;

    public void calcularConversaoDeMoedas(){
        valorDeConversao = 1 / valorDaCotacao;

        exibirDadosDeConversao();
    }

    public void exibirDadosDeConversao(){
        String valorConversaoComDoisDecimais = String.format("%.2f", valorDeConversao);
        System.out.println("PERFECT, GOOD VOYAGE 😊,FOR WHAT ! ");
        System.out.println("1 " + nomeMoedaOrigem + " equivale a " + valorConversaoComDoisDecimais + " " + nomeMoedaDestino );
        System.out.println("money, money ,money 🤑 🫰 💰 💴. ");
    }

    public void pegarDadosDoUsuario(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("Qual a moeda de origem? ");
        nomeMoedaOrigem = leitor.nextLine();

        System.out.println("Qual a moeda de destino? ");
        nomeMoedaDestino = leitor.nextLine();

        System.out.println("Quanto custa 1 " + nomeMoedaOrigem + " em " + nomeMoedaDestino + "?");
        valorDaCotacao = leitor.nextDouble();

        calcularConversaoDeMoedas();


    }








}
