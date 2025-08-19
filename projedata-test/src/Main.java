import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        List<Funcionario> funcionarios = new ArrayList<>();

        DateTimeFormatter dataFormatada = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // 3.1 – Inserir todos os funcionários, na mesma ordem e informações da tabela acima.
        funcionarios.add(new Funcionario("Maria", LocalDate.parse("18/10/2000", dataFormatada), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.parse("12/05/1990", dataFormatada), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.parse("02/05/1961", dataFormatada), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.parse("14/10/1988", dataFormatada), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.parse("05/01/1995", dataFormatada), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.parse("19/11/1999", dataFormatada), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.parse("31/03/1993", dataFormatada), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.parse("08/07/1994", dataFormatada), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloisa", LocalDate.parse("24/05/2003", dataFormatada), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.parse("02/09/1996", dataFormatada), new BigDecimal("2799.93"), "Gerente"));



        // 3.2 – Remover o funcionário “João” da lista
        funcionarios.removeIf(f -> f.getNome().equalsIgnoreCase("João"));

        // 3.3 – Imprimir todos os funcionários com todas suas informações, sendo que:
        System.out.println("\n*********************");
        System.out.println("3.3 - Imprimir todos os funcionários com todas suas informações\n");

        for (Funcionario f : funcionarios) {
            System.out.println(f);
        }

        //3.4 – Os funcionários receberam 10% de aumento de salário, atualizar a lista de funcionários com novo valor
        for (Funcionario f : funcionarios) {
            BigDecimal aumento = f.getSalario().multiply(new BigDecimal("0.10"));
            BigDecimal novoSalario = f.getSalario().add(aumento);
            f.setSalario(novoSalario);
        }

        //3.5 – Agrupar os funcionários por função em um MAP, sendo a chave a “função” e o valor a “lista de funcionários”.
        Map<String, List<Funcionario>> funcionariosPorFuncao = funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));

        //3.6 – Imprimir os funcionários, agrupados por função.
        System.out.println("\n*********************");
        System.out.println("3.6 – Imprimir os funcionários, agrupados por função\n");

        funcionariosPorFuncao.forEach((funcao, lista) -> {
            lista.forEach(System.out::println);
        });

        //3.8 – Imprimir os funcionários que fazem aniversário no mês 10 e 12.
        System.out.println("\n*********************");
        System.out.println("3.8 – Imprimir os funcionários que fazem aniversário no mês 10 e 12.\n");

        funcionarios.stream()
                .filter(f -> {
                    int mesNascimento = f.getDataNascimento().getMonthValue();
                    return mesNascimento == 10 || mesNascimento == 12;
                }).forEach(System.out::println);

        //3.9 – Imprimir o funcionário com a maior idade, exibir os atributos: nome e idade.



        //3.10 – Imprimir a lista de funcionários por ordem alfabética.
        System.out.println("\n*********************");
        System.out.println("3.10 – Imprimir a lista de funcionários por ordem alfabética\n");

        funcionarios.stream().sorted(Comparator.comparing(Funcionario::getNome))
                .forEach(System.out::println);

        //3.11 – Imprimir o total dos salários dos funcionários.
        System.out.println("\n*********************");
        System.out.println("3.11 – Imprimir o total dos salários dos funcionários.\n");

        BigDecimal salarioTotal = BigDecimal.ZERO;
        for (Funcionario f : funcionarios) {
            salarioTotal = salarioTotal.add(f.getSalario());
        }

        System.out.println("Salário total: " + salarioTotal);

        //3.12 – Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$1212.00.
        System.out.println("\n*********************");
        System.out.println("3.12 – Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$1212.00\n");

        BigDecimal salarioMinimo = new BigDecimal(1212.00);
        for (Funcionario f : funcionarios) {
            BigDecimal quantidadeSalarioMinimo = f.getSalario().divide(salarioMinimo, 2);
            System.out.println(f.getNome() + " ganha " + quantidadeSalarioMinimo + " salários mínimos");
        }
    }
}