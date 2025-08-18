import java.util.Scanner;
public class objetoAviao {
    public static void main(String [] args ) {
        Scanner ler = new Scanner(System.in);
        String tipo;
        String cor;
        int velocidade;
        int QtDeAssento;
        Aviao a1 = new Aviao ();
        Aviao a2 = new Aviao ();
        Aviao a3 = new Aviao ();

        System.out.println ("insira o tipo do avião: ");
        tipo = ler.nextLine();
        System.out.println ("insira a cor do avião: ");
        cor = ler.nextLine();
        System.out.println ("insira a velocidade do avião: ");
        velocidade = ler.nextInt();
        System.out.println ("insira quantos asssentos tem no avião: ");
        QtDeAssento = ler.nextInt();

        a1.setTipo(tipo);
        a1.setCor(cor);
        a1.setVelocidade(velocidade);
        a1.setQtDeAssento(QtDeAssento);

        System.out.println("---- os dados do segundo avião são: ----");
        System.out.println(a1.getTipo());
        System.out.println(a1.getCor());
        System.out.println(a1.getVelocidade());
        System.out.println(a1.getQtDeAssento());


        System.out.println ("insira o tipo do avião: ");
        tipo = ler.nextLine();
        tipo = ler.nextLine();
        System.out.println ("insira a cor do avião: ");
        cor = ler.nextLine();
        System.out.println ("insira a velocidade do avião: ");
        velocidade = ler.nextInt();
        System.out.println ("insira quantos asssentos tem no avião: ");
        QtDeAssento = ler.nextInt();

        a2.setTipo(tipo);
        a2.setCor(cor);
        a2.setVelocidade(velocidade);
        a2.setQtDeAssento(QtDeAssento);

        System.out.println("---- os dados do terceiro avião são: ----");
        System.out.println(a1.getTipo());
        System.out.println(a1.getCor());
        System.out.println(a1.getVelocidade());
        System.out.println(a1.getQtDeAssento());

        System.out.println ("insira o tipo do avião: ");
        tipo = ler.nextLine();
        tipo = ler.nextLine();
        System.out.println ("insira a cor do avião: ");
        cor = ler.nextLine();
        System.out.println ("insira a velocidade do avião: ");
        velocidade = ler.nextInt();
        System.out.println ("insira quantos asssentos tem no avião: ");
        QtDeAssento = ler.nextInt();

        a3.setTipo(tipo);
        a3.setCor(cor);
        a3.setVelocidade(velocidade);
        a3.setQtDeAssento(QtDeAssento);

    }
}
