public class SistemaEscolar {

    public static void main(String[] args) {
        // Inicializa o Scanner para receber a entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // --- Variáveis para armazenar as 8 notas de entrada ---
        double[] notas = new double[8];
        String[] nomesNotas = {
            "1ª nota do 1º Bimestre", "2ª nota do 1º Bimestre",
            "1ª nota do 2º Bimestre", "2ª nota do 2º Bimestre",
            "1ª nota do 3º Bimestre", "2ª nota do 3º Bimestre",
            "1ª nota do 4º Bimestre", "2ª nota do 4º Bimestre"
        };

        System.out.println("--- CÁLCULO DE MÉDIAS ANUAIS ---");
        System.out.println("Por favor, insira as 8 notas anuais do aluno:");

        // Loop para coletar as 8 notas
        for (int i = 0; i < 8; i++) {
            // Garante que a entrada seja um número válido
            boolean entradaValida = false;
            while (!entradaValida) {
                try {
                    System.out.printf("%s: ", nomesNotas[i]);
                    notas[i] = scanner.nextDouble();
                    if (notas[i] < 0 || notas[i] > 10) {
                        System.out.println("Nota inválida. Por favor, insira um valor entre 0 e 10.");
                    } else {
                        entradaValida = true;
                    }
                } catch (java.util.InputMismatchException e) {
                    System.out.println("Entrada inválida. Por favor, insira um número.");
                    scanner.next(); // Limpa o buffer do scanner
                }
            }
        }
        
        // Fecha o scanner após a coleta dos dados
        scanner.close();

        // --- 1. Cálculo das Médias Bimestrais ---
        // Assume-se que cada bimestre é a média de 2 notas.
        double mediaBimestral1 = (notas[0] + notas[1]) / 2.0;
        double mediaBimestral2 = (notas[2] + notas[3]) / 2.0;
        double mediaBimestral3 = (notas[4] + notas[5]) / 2.0;
        double mediaBimestral4 = (notas[6] + notas[7]) / 2.0;

        // --- 2. Cálculo das Médias Semestrais ---
        // 1º Semestre: Média do 1º e 2º Bimestre
        double mediaSemestral1 = (mediaBimestral1 + mediaBimestral2) / 2.0;
        // 2º Semestre: Média do 3º e 4º Bimestre
        double mediaSemestral2 = (mediaBimestral3 + mediaBimestral4) / 2.0;

        // --- 3. Cálculo da Média Final ---
        // Média Final: Média dos 2 Semestres
        double mediaFinal = (mediaSemestral1 + mediaSemestral2) / 2.0;


        // --- Apresentação dos Resultados ---
        System.out.println("\n========================================");
        System.out.println("             RESULTADOS FINAIS            ");
        System.out.println("========================================");

        // Uso do printf para formatar as notas com uma casa decimal (%.1f)
        // para se adequar ao exemplo fornecido.

        System.out.println("\nPRIMEIRO SEMESTRE:");
        System.out.printf("1º Bimestre: %.1f\n", mediaBimestral1);
        System.out.printf("2º Bimestre: %.1f\n", mediaBimestral2);
        System.out.println("----------------------");
        System.out.printf("1º Semestre: %.1f\n", mediaSemestral1);

        System.out.println("\nSEGUNDO SEMESTRE:");
        System.out.printf("3º Bimestre: %.1f\n", mediaBimestral3);
        System.out.printf("4º Bimestre: %.1f\n", mediaBimestral4);
        System.out.println("-----------------------");
        System.out.printf("2º Semestre: %.1f\n", mediaSemestral2);

        System.out.println("\n========================================");
        System.out.printf("Média Final: %.1f\n", mediaFinal);
        System.out.println("========================================");
    }
}