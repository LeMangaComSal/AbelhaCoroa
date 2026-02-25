import java.util.Objects;
import java.util.Scanner;
import static java.lang.System.out;

public class exercicio2 {
    static void main() {
        Scanner teclado = new Scanner(System.in);

        double nota1;
        double nota2;
        double nota3;
        double nota4;
        double notaExame;

        out.println("Insira as notas: ");
        nota1= teclado.nextDouble();
        nota2= teclado.nextDouble();
        nota3= teclado.nextDouble();
        nota4= teclado.nextDouble();

        double result = nota1*2 + nota2*3 + nota3*4 + nota4*1;
        double resultFinal = result/10;

        if (nota1 > 10 | nota2 > 10 | nota3 > 10 | nota4 > 10) {
            out.println("Valor maior que 10 é inviavel...");
        } else {
        if (resultFinal >= 7.0) {
            out.println("Aprovado!");
            out.println("Sua nota foi:" +resultFinal);
        } else if (resultFinal >= 5.0 && resultFinal <= 6.9) {
                out.println("Aluno em exame.");
                out.print("Nota exame: ");
                notaExame = teclado.nextDouble();

                double resultEx = notaExame/2 + resultFinal/2;

                if (resultEx >= 5) {
                    out.println("Aprovado!");
                    out.println("Sua nota foi: " +resultEx);
                } else {
                    out.println("Reprovado...");
                    out.println("Sua nota foi: " +resultEx);
                }
        } else {
            out.println("Reprovado...");
            out.println("Sua nota foi: " +resultFinal);
        }
        }
    }
}
