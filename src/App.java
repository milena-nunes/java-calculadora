import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        String ask = "s";
        while (ask.equals("s")) {
            System.out.println("Digite um número: ");
            int number1 = scanner.nextInt();
            System.out.println("Qual operação deseja executar digite +,-,x ou /: ");
            String operation = scanner.next();
            System.out.println("Digite mais um número: ");
            int number2 = scanner.nextInt();
            System.out.println(number1 + operation + number2);
            if (operation.equals("-")) {
                Calcular calcular = new Calcular();
                int sub = calcular.subtrair(number1, number2);
                System.out.println(sub);

            }else if (operation.equals("+")) {
                Calcular calcular = new Calcular();
                int soma = calcular.somar(number1, number2);
                System.out.println(soma);
            
            }else if (operation.equals("x")) { 
                Calcular calcular = new Calcular();
                int multiplicar = calcular.multiplicar(number1, number2);
                System.out.println(multiplicar);
            
            }else if (operation.equals("/")) {
                Calcular calcular = new Calcular();
                int dividir = calcular.dividir(number1, number2);
                System.out.println(dividir);
            
            }
            else {{
                System.out.println("Operação invalida");
            }}
            System.out.println("Quer continuar? s/n"); 
            ask = scanner.next();
        }
        
        scanner.close();
    }
}
