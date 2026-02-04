/*
 Projeto: Controle de Gastos Pessoais (Console)
 Objetivo:
 - Resolver um problema real: acompanhar despesas e entender para onde o dinheiro vai
 - Praticar lógica, validação de entrada, organização de código e evolução incremental
 Próximas evoluções:
 - Listar gastos por categoria
 - Total por mês
 - Salvar e carregar dados (arquivo)
*/

import java.util.ArrayList;
import java.util.Scanner;

class Expense {
    String description;
    String category;
    double value;

    Expense(String description, String category, double value) {
        this.description = description;
        this.category = category;
        this.value = value;
    }
}

public class Main {
    static final Scanner sc = new Scanner(System.in);
    static final ArrayList<Expense> expenses = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== CONTROLE DE GASTOS ===");
            System.out.println("1) Registrar gasto");
            System.out.println("2) Listar gastos");
            System.out.println("3) Ver total gasto");
            System.out.println("0) Sair");
            System.out.print("Escolha: ");

            String option = sc.nextLine().trim();

            switch (option) {
                case "1" -> addExpense();
                case "2" -> listExpenses();
                case "3" -> showTotal();
                case "0" -> {
                    System.out.println("Saindo...");
                    return;
                }
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    static void addExpense() {
        System.out.print("Descrição: ");
        String description = sc.nextLine().trim();
        if (description.isEmpty()) {
            System.out.println("Descrição não pode ser vazia.");
            return;
        }

        System.out.print("Categoria (ex: Alimentação, Transporte): ");
        String category = sc.nextLine().trim();
        if (category.isEmpty()) {
            System.out.println("Categoria não pode ser vazia.");
            return;
        }

        System.out.print("Valor (ex: 12.50): ");
        String valueText = sc.nextLine().trim().replace(",", ".");
        double value;

        try {
            value = Double.parseDouble(valueText);
        } catch (NumberFormatException e) {
            System.out.println("Valor inválido.");
            return;
        }

        if (value <= 0) {
            System.out.println("O valor precisa ser maior que zero.");
            return;
        }

        expenses.add(new Expense(description, category, value));
        System.out.println("Gasto registrado com sucesso!");
    }

    static void listExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("Nenhum gasto registrado ainda.");
            return;
        }

        System.out.println("\n--- Gastos registrados ---");
        for (int i = 0; i < expenses.size(); i++) {
            Expense e = expenses.get(i);
            System.out.printf("%d) %s | %s | R$ %.2f%n", (i + 1), e.description, e.category, e.value);
        }
    }

    static void showTotal() {
        if (expenses.isEmpty()) {
            System.out.println("Total: R$ 0,00");
            return;
        }

        double total = 0;
        for (Expense e : expenses) total += e.value;

        System.out.printf("Total gasto: R$ %.2f%n", total);
    }
}
