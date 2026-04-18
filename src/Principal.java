import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Principal {
    private static final BigDecimal SALARIO_MINIMO = new BigDecimal("1212.00");
    private static final List<Funcionario> funcionarios = new ArrayList<>();

    public static void main(String[] args) {
        // 3.1 – Inserir todos os funcionários
        inserirFuncionarios();
        
        System.out.println("===== FUNCIONÁRIOS INSERIDOS =====");
        imprimirFuncionarios();

        // 3.2 – Remover o funcionário "João" da lista
        System.out.println("\n===== REMOVENDO JOÃO =====");
        removerFuncionario("João");
        System.out.println("João removido com sucesso!");

        // 3.3 – Imprimir todos os funcionários
        System.out.println("\n===== TODOS OS FUNCIONÁRIOS =====");
        imprimirFuncionarios();

        // 3.4 – Aumento de 10% de salário
        System.out.println("\n===== APLICANDO AUMENTO DE 10% =====");
        aplicarAumento();
        imprimirFuncionarios();

        // 3.5 – Agrupar por função
        System.out.println("\n===== FUNCIONÁRIOS AGRUPADOS POR FUNÇÃO =====");
        Map<String, List<Funcionario>> agrupadosPorFuncao = agruparPorFuncao();

        // 3.6 – Imprimir agrupados por função
        imprimirAgrupados(agrupadosPorFuncao);

        // 3.8 – Imprimir aniversariantes de outubro e dezembro
        System.out.println("\n===== ANIVERSARIANTES EM OUTUBRO E DEZEMBRO =====");
        imprimirAniversariantes();

        // 3.9 – Imprimir funcionário com maior idade
        System.out.println("\n===== FUNCIONÁRIO COM MAIOR IDADE =====");
        imprimirMaiorIdade();

        // 3.10 – Imprimir por ordem alfabética
        System.out.println("\n===== FUNCIONÁRIOS EM ORDEM ALFABÉTICA =====");
        imprimirAlfabetica();

        // 3.11 – Total de salários
        System.out.println("\n===== TOTAL DE SALÁRIOS =====");
        imprimirTotalSalarios();

        // 3.12 – Quantos salários mínimos cada funcionário ganha
        System.out.println("\n===== SALÁRIOS MÍNIMOS POR FUNCIONÁRIO =====");
        imprimirSalariosMinimos();
    }

    private static void inserirFuncionarios() {
        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador de máquina"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador de máquina"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Diretor"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador de máquina"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));
    }

    private static void removerFuncionario(String nome) {
        funcionarios.removeIf(f -> f.getNome().equalsIgnoreCase(nome));
    }

    private static void imprimirFuncionarios() {
        imprimirCabecalho();
        for (Funcionario f : funcionarios) {
            imprimirFuncionarioFormatado(f);
        }
    }

    private static void imprimirCabecalho() {
        System.out.printf("%-20s %-12s %-15s %-25s%n", "Nome", "Nascimento", "Salário", "Função");
        System.out.println("-".repeat(75));
    }

    private static void imprimirFuncionarioFormatado(Funcionario f) {
        System.out.printf("%-20s %-12s %-15s %-25s%n", 
                         f.getNome(), 
                         f.getDataNascimentoFormatada(), 
                         f.getSalarioFormatado(), 
                         f.getFuncao());
    }

    private static void aplicarAumento() {
        for (Funcionario f : funcionarios) {
            BigDecimal novoSalario = f.getSalario().multiply(new BigDecimal("1.10"));
            f.setSalario(novoSalario);
        }
    }

    private static Map<String, List<Funcionario>> agruparPorFuncao() {
        return funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));
    }

    private static void imprimirAgrupados(Map<String, List<Funcionario>> agrupados) {
        agrupados.forEach((funcao, lista) -> {
            System.out.println("\n" + funcao + ":");
            for (Funcionario f : lista) {
                System.out.println("  " + f.getNome() + " - " + f.getSalarioFormatado());
            }
        });
    }

    private static void imprimirAniversariantes() {
        List<Funcionario> aniversariantes = funcionarios.stream()
                .filter(f -> f.getDataNascimento().getMonthValue() == 10 || 
                             f.getDataNascimento().getMonthValue() == 12)
                .collect(Collectors.toList());
        
        if (aniversariantes.isEmpty()) {
            System.out.println("Nenhum funcionário faz aniversário em outubro ou dezembro.");
        } else {
            imprimirCabecalho();
            for (Funcionario f : aniversariantes) {
                imprimirFuncionarioFormatado(f);
            }
        }
    }

    private static void imprimirMaiorIdade() {
        Funcionario maiorIdade = funcionarios.stream()
                .max(Comparator.comparingInt(Funcionario::getIdade))
                .orElse(null);
        
        if (maiorIdade != null) {
            System.out.println("Nome: " + maiorIdade.getNome() + ", Idade: " + maiorIdade.getIdade() + " anos");
        }
    }

    private static void imprimirAlfabetica() {
        List<Funcionario> ordenados = funcionarios.stream()
                .sorted(Comparator.comparing(Funcionario::getNome))
                .collect(Collectors.toList());
        
        imprimirCabecalho();
        for (Funcionario f : ordenados) {
            imprimirFuncionarioFormatado(f);
        }
    }

    private static void imprimirTotalSalarios() {
        BigDecimal total = funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("pt", "BR"));
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        DecimalFormat df = new DecimalFormat("#,##0.00", symbols);
        
        System.out.println("Total: " + df.format(total));
    }

    private static void imprimirSalariosMinimos() {
        for (Funcionario f : funcionarios) {
            BigDecimal quantidadeMinimos = f.getSalario().divide(SALARIO_MINIMO, 2, java.math.RoundingMode.HALF_UP);
            System.out.println(f.getNome() + ": " + quantidadeMinimos);
        }
    }
}
