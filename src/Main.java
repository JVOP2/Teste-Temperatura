import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EstacaoMeteorologica estacao = new EstacaoMeteorologica();
        Display display1 = new Display("Display 1");
        Display display2 = new Display("Display 2");
        
        estacao.adicionarObservador(display1);
        estacao.adicionarObservador(display2);
        
        Scanner scanner = new Scanner(System.in);
        String comando;
        
        System.out.println("Digite 'Est1' para ver informações da estação ou 'sair' para terminar:");
        
        while (!(comando = scanner.nextLine()).equals("sair")) {
            if (comando.equals("Est1")) {
                System.out.println("\n=== Demonstração da Estação Meteorológica ===");
                
                estacao.setTemperatura(25.3);
                System.out.println();
                
                estacao.setTemperatura(30.1);
                System.out.println();
                
                System.out.println("Display 1 removido da lista de observadores.");
                estacao.removerObservador(display1);
                estacao.setTemperatura(22.7);
                System.out.println();
                
                System.out.println("Digite 'Est1' novamente para repetir ou 'sair' para terminar:");
            } else {
                System.out.println("Comando não reconhecido. Digite 'Est1' ou 'sair':");
            }
        }
        
        scanner.close();
    }
}