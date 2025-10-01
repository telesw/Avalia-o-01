package avaliacao;

import java.util.Scanner;

public class atividade1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Digite sua 1º nota: ");
        double nota1 = input.nextDouble();

        System.out.print("Digite sua 2º nota: ");
        double nota2 = input.nextDouble();

        System.out.print("Digite sua 3º nota: ");
        double nota3 = input.nextDouble();

        System.out.print("Digite sua 4º nota: ");
        double nota4 = input.nextDouble();

        System.out.print("Digite sua 5º nota: ");
        double nota5 = input.nextDouble();

        System.out.print("Digite sua 6º nota: ");
        double nota6 = input.nextDouble();

        System.out.print("Digite sua 7º nota: ");
        double nota7 = input.nextDouble();

        System.out.print("Digite sua 8º nota: ");
        double nota8 = input.nextDouble();


        double mediaBimestral1 = (nota1 + nota2) / 2;
        double mediaBimestral2 = (nota3 + nota4) / 2;
        double mediaSemestre1 = (nota1 + nota2 + nota3 + nota4) / 4;

        double mediaBimestral3 = (nota5 + nota6) / 2;
        double mediaBimestral4 = (nota7 + nota8) / 2;
        double mediaSemestre2 = (nota5 + nota6 + nota7 + nota8) / 4;

        double mediaFinal = (nota1 + nota2 + nota3 + nota4 + nota5 + nota6 + nota7 + nota8) / 8;


        System.out.println("Media do 1º bimestre: " + mediaBimestral1);
        System.out.println("Media do 2º bimestre: " + mediaBimestral2);
        System.out.println("Media do 1º semestre: " + mediaSemestre1);

        System.out.println("Media do 3º bimestre: " + mediaBimestral3);
        System.out.println("Media do 4º bimestre: " + mediaBimestral4);
        System.out.println("Media do 2º semestre: " + mediaSemestre2);

        System.out.println("A media final é: " + mediaFinal);


    }
}
