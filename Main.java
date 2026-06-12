
import java.util.Scanner;

public class Main {
    static double resultado = 0;
    static String forma = "";

    public static void main(String[] args) {

        int option;
        boolean invalido = false;

        Scanner ler = new Scanner(System.in);

        System.out.println("===== CALCULADORA DE ÁREAS =====\n");

        System.out.println("1 - Calcular a área do Retângulo");
        System.out.println("2 - Calcular a área do Triângulo");
        System.out.println("3 - Calcular a área do Círculo");
        System.out.println("4 - Calcular a área de uma Caixa");
        System.out.println("5 - Calcular a área de um Tubo");
        System.out.println("6 - Calcular a área de uma Bola");

        System.out.print("\nDigite o número correspondente: ");
        option = ler.nextInt();

        System.out.println();

        switch(option) {

            case 1:
                Retangulo(ler);
                break;

            case 2:
                Triangulo(ler);
                forma = "Triângulo";
                break;

            case 3:
                Circulo(ler);
                forma = "Círculo";
                break;

            case 4:
                Caixa(ler);
                forma = "Caixa";
                break;

            case 5:
                Tubo(ler);
                forma = "Tubo";
                break;

            case 6:
                Bola(ler);
                forma = "Bola";
                break;

            default:
                System.out.println("Opção inválida!");
                invalido = true;
        }

        if (!invalido) {
            System.out.printf(
                "\nO resultado para o cálculo da área de %s é %.2f\n",
                forma,
                resultado
            );
        }

        ler.close();
    }

    public static void Retangulo(Scanner ler) {

        float base, altura;

        System.out.print("Digite a medida da base: ");
        base = ler.nextFloat();

        System.out.print("Digite a medida da altura: ");
        altura = ler.nextFloat();

        forma = "Retângulo";
        resultado = base * altura;
    }

    public static void Triangulo(Scanner ler) {

        float base, altura;

        System.out.print("Digite a medida da base: ");
        base = ler.nextFloat();

        System.out.print("Digite a medida da altura: ");
        altura = ler.nextFloat();

        resultado = (base * altura) / 2;
    }

    public static void Circulo(Scanner ler) {

        float raio;

        System.out.print("Digite a medida do raio: ");
        raio = ler.nextFloat();

        resultado = Math.PI * Math.pow(raio, 2);
    }

    public static void Caixa(Scanner ler) {

        float base, altura, largura;

        System.out.print("Digite a medida da base: ");
        base = ler.nextFloat();

        System.out.print("Digite a medida da altura: ");
        altura = ler.nextFloat();

        System.out.print("Digite a medida da largura: ");
        largura = ler.nextFloat();

        resultado = 2 * ((base * altura) + (base * largura) + (altura * largura));
    }

    public static void Tubo(Scanner ler) {

        float raio, altura;

        System.out.print("Digite a medida do raio: ");
        raio = ler.nextFloat();

        System.out.print("Digite a medida da altura: ");
        altura = ler.nextFloat();

        resultado = 2 * Math.PI * raio * (raio + altura);
    }

    public static void Bola(Scanner ler) {

        float raio;

        System.out.print("Digite a medida do raio: ");
        raio = ler.nextFloat();

        resultado = 4 * Math.PI * Math.pow(raio, 2);
    }
}

