import java.util.Scanner;

//@ADM_22MaR2026 Exercicio Módulo 1: JAVA. Tarefa2: Gravidade
public class Main {
    public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
        System.out.println("Introduda o valor do peso na terra:");
        double pesoTerra = in.nextDouble();
        double pesoLua = pesoTerra * 0.17;
        System.out.println("Sendo o peso na terra de: "+pesoTerra+" Kg, o peso na lua é de: "+pesoLua+" Kg");
    }
}