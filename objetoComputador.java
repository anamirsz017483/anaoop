import java.util.Scanner;
public class objetoComputador {
    public static void main (String [] args ){
        Scanner ler = new Scanner(System.in);
        String nome;
        String estilo;
        String funcao;
        String cor;
        computador c1 = new computador ();

        System.out.println ("insira o nome do computador: ");
        nome = ler.nextLine();
        System.out.println("insira o estilo do computador: ");
        estilo = ler.nextLine();
        System.out.println ("insira a funcao que o computador faz: ");
        funcao = ler.nextLine();
        System.out.println("insira a cor do computador: ");
        cor = ler.nextLine();

        c1.setNome(nome);
        c1.setEstilo(estilo);
        c1.setFuncao(funcao);
        c1.setCor(cor);

        System.out.println("---mostre os dados do computador---");
        System.out.println(c1.getNome());
        System.out.println(c1.getEstilo());
        System.out.println(c1.getFuncao());
        System.out.println(c1.getCor());

    }
}