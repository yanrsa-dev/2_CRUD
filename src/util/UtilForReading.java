package util;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public final class UtilForReading {
     public static String[] lerLista(Scanner sc, String nomeItem) {
        List<String> itens = new ArrayList<>();

        while (true) {
            System.out.print(nomeItem
                    + " (digite 'f' para terminar; 'f' sem itens registra NULL): ");
            String item = sc.nextLine().trim();

            if (item.equalsIgnoreCase("f")) {
                break;
            }
            if (!item.isEmpty()) {
                itens.add(item);
            }
        }

        return itens.isEmpty() ? null : itens.toArray(new String[0]);
    }

    public static String lerOpcional(Scanner sc, String pergunta) {
        System.out.print(pergunta + ": ");
        String valor = sc.nextLine().trim();
        return valor.isEmpty() ? null : valor;
    }

    public static String lerTextoAtualizacao(Scanner sc, String pergunta, String valorAtual,
            boolean permiteNull) {
        System.out.print(pergunta + " (ENTER para manter"
                + (permiteNull ? ", NULL para limpar" : "") + "): ");
        String valor = sc.nextLine().trim();
        if (valor.isEmpty() || (!permiteNull && valor.equalsIgnoreCase("NULL"))) {
            return valorAtual;
        }
        return valor.equalsIgnoreCase("NULL") ? null : valor;
    }

    public static Date lerDataAtualizacao(Scanner sc, String pergunta, Date valorAtual) {
        System.out.print(pergunta + " (ENTER para manter, NULL para limpar): ");
        String valor = sc.nextLine().trim();
        if (valor.isEmpty()) {
            return valorAtual;
        }
        return valor.equalsIgnoreCase("NULL") ? null : Date.valueOf(valor);
    }

    public static BigDecimal lerBigDecimalAtualizacao(Scanner sc, String pergunta,
            BigDecimal valorAtual) {
        System.out.print(pergunta + " (ENTER para manter, NULL para limpar): ");
        String valor = sc.nextLine().trim();
        if (valor.isEmpty()) {
            return valorAtual;
        }
        return valor.equalsIgnoreCase("NULL") ? null : new BigDecimal(valor);
    }

    public static Integer lerIntegerAtualizacao(Scanner sc, String pergunta, Integer valorAtual) {
        System.out.print(pergunta + " (ENTER para manter, NULL para limpar): ");
        String valor = sc.nextLine().trim();
        if (valor.isEmpty()) {
            return valorAtual;
        }
        return valor.equalsIgnoreCase("NULL") ? null : Integer.valueOf(valor);
    }

    public static Integer lerIntegerAtualizacaoObrigatoria(Scanner sc, String pergunta,
            Integer valorAtual) {
        System.out.print(pergunta + " (ENTER para manter): ");
        String valor = sc.nextLine().trim();
        return valor.isEmpty() ? valorAtual : Integer.valueOf(valor);
    }

    public static Short lerShortAtualizacao(Scanner sc, String pergunta, Short valorAtual) {
        System.out.print(pergunta + " (ENTER para manter, NULL para limpar): ");
        String valor = sc.nextLine().trim();
        if (valor.isEmpty()) {
            return valorAtual;
        }
        return valor.equalsIgnoreCase("NULL") ? null : Short.valueOf(valor);
    }

    public static Double lerDoubleAtualizacao(Scanner sc, String pergunta, Double valorAtual) {
        System.out.print(pergunta + " (ENTER para manter, NULL para limpar): ");
        String valor = sc.nextLine().trim();
        if (valor.isEmpty()) {
            return valorAtual;
        }
        return valor.equalsIgnoreCase("NULL") ? null : Double.valueOf(valor);
    }

    public static String[] lerListaAtualizacao(Scanner sc, String nomeLista, String[] valoresAtuais) {
        List<String> itens = new ArrayList<>();
        System.out.print(nomeLista
                + " (ENTER para manter, NULL para limpar, f para terminar a nova lista): ");
        String primeiroItem = sc.nextLine().trim();

        if (primeiroItem.isEmpty()) {
            return valoresAtuais;
        }
        if (primeiroItem.equalsIgnoreCase("NULL")) {
            return null;
        }
        if (!primeiroItem.equalsIgnoreCase("f")) {
            itens.add(primeiroItem);
        }

        while (!primeiroItem.equalsIgnoreCase("f")) {
            System.out.print("Outro valor (ou f para terminar): ");
            String item = sc.nextLine().trim();
            if (item.equalsIgnoreCase("f")) {
                break;
            }
            if (!item.isEmpty()) {
                itens.add(item);
            }
        }

        return itens.isEmpty() ? valoresAtuais : itens.toArray(new String[0]);
    }

    public static Date lerDataOpcional(Scanner sc, String pergunta) {
        String valor = lerOpcional(sc, pergunta);
        return valor == null ? null : Date.valueOf(valor);
    }

    public static BigDecimal lerBigDecimalOpcional(Scanner sc, String pergunta) {
        String valor = lerOpcional(sc, pergunta);
        return valor == null ? null : new BigDecimal(valor);
    }

    public static Integer lerIntegerOpcional(Scanner sc, String pergunta) {
        String valor = lerOpcional(sc, pergunta);
        return valor == null ? null : Integer.valueOf(valor);
    }

    public static Short lerShortOpcional(Scanner sc, String pergunta) {
        String valor = lerOpcional(sc, pergunta);
        return valor == null ? null : Short.valueOf(valor);
    }

    public static Double lerDoubleOpcional(Scanner sc, String pergunta) {
        String valor = lerOpcional(sc, pergunta);
        return valor == null ? null : Double.valueOf(valor);
    }
}
