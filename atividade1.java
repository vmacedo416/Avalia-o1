import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Informe a primeira nota do 1º Mensal: ");
        Double nota1 = input.nextDouble();

        System.out.print("Informe a segunda nota do 2º Mensal: ");
        Double nota2 = input.nextDouble();

        System.out.print("Informe a terceira nota do 3º Mensal: ");
        Double nota3 = input.nextDouble();

        System.out.print("Informe a quarta nota do 4º Mensal: ");
        Double nota4 = input.nextDouble();

        System.out.print("Informe a quina nota do 5º Mensal: ");
        Double nota5 = input.nextDouble();

        System.out.print("Informe a sexta nota do 6º Mensal: ");
        Double nota6 = input.nextDouble();

        System.out.print("Informe a setima nota do 7º Mensal: ");
        Double nota7 = input.nextDouble();

        System.out.print("Informe a oitava nota do 8º Mensal: ");
        Double nota8 = input.nextDouble();

        input.close();

        Double bimestre1 = (nota1 + nota2) / 2;
        Double bimestre2 = (nota3 + nota4) / 2;
        Double semestre1 = (bimestre1 + bimestre2) / 2;

        Double bimestre3 = (nota5 + nota6) / 2;
        Double bimestre4 = (nota7 + nota8) / 2;
        Double semestre2 = (bimestre3 + bimestre4) / 2;

        Double mediaFinal = (semestre1 + semestre2) / 2;

        System.out.println("------------------|");
        System.out.println("1º Bimestre: " + bimestre1);
        System.out.println("2º Bimestre: " + bimestre2);
        System.out.println("1º Semestre: " + semestre1);
        System.out.println("------------------|");
        System.out.println("3º Bimestre: " + bimestre3);
        System.out.println("4º Bimestre: " + bimestre4);
        System.out.println("2º Semestre: " + semestre2);
        System.out.println("------------------|");
        System.out.println("Média FInal: " + mediaFinal);
        System.out.println("------------------|");
    }
}