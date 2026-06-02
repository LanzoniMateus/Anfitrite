package anfitrite.util;

import java.awt.Dimension;

import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class Util {

    public static String lerTexto(String mensagem) {
        String texto = JOptionPane.showInputDialog(null, mensagem, "Anfitrite", JOptionPane.QUESTION_MESSAGE);
        if (texto == null) {
            return "";
        }
        return texto;
    }

    public static int lerInt(String mensagem) {
        int valor = 0;
        boolean valido = false;
        while (!valido) {
            String entrada = JOptionPane.showInputDialog(null, mensagem, "Anfitrite", JOptionPane.QUESTION_MESSAGE);
            if (entrada == null) {
                return 0;
            }
            try {
                valor = Integer.parseInt(entrada);
                valido = true;
            } catch (NumberFormatException e) {
                exibirErro("Valor inválido. Digite um número inteiro.");
            }
        }
        return valor;
    }

    public static int lerIntFaixa(String mensagem, int min, int max) {
        int valor = 0;
        boolean valido = false;
        while (!valido) {
            valor = lerInt(mensagem + "\n(valor entre " + min + " e " + max + ")");
            if (valor >= min && valor <= max) {
                valido = true;
            } else {
                exibirErro("O valor deve estar entre " + min + " e " + max + ".");
            }
        }
        return valor;
    }

    public static double lerDouble(String mensagem) {
        double valor = 0;
        boolean valido = false;
        while (!valido) {
            String entrada = JOptionPane.showInputDialog(null, mensagem, "Anfitrite", JOptionPane.QUESTION_MESSAGE);
            if (entrada == null) {
                return 0;
            }
            try {
                valor = Double.parseDouble(entrada.replace(",", "."));
                valido = true;
            } catch (NumberFormatException e) {
                exibirErro("Valor inválido. Digite um número decimal.");
            }
        }
        return valor;
    }

    public static double lerDoubleFaixa(String mensagem, double min, double max) {
        double valor = 0;
        boolean valido = false;
        while (!valido) {
            valor = lerDouble(mensagem + "\n(valor entre " + min + " e " + max + ")");
            if (valor >= min && valor <= max) {
                valido = true;
            } else {
                exibirErro("O valor deve estar entre " + min + " e " + max + ".");
            }
        }
        return valor;
    }

    public static String lerTextoObrigatorio(String mensagem) {
        String texto = "";
        boolean valido = false;
        while (!valido) {
            texto = lerTexto(mensagem);
            if (texto != null && !texto.trim().isEmpty()) {
                valido = true;
            } else {
                exibirErro("Este campo não pode ficar em branco.");
            }
        }
        return texto;
    }

    public static void exibirMensagem(String mensagem) {
        JOptionPane.showMessageDialog(null, mensagem, "Anfitrite", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void exibirMensagemLonga(String mensagem) {
        JTextArea area = new JTextArea(mensagem);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 13));
        area.setCaretPosition(0);

        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(500, 400));

        JOptionPane.showMessageDialog(null, scroll, "Anfitrite", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void exibirErro(String mensagem) {
        JOptionPane.showMessageDialog(null, mensagem, "Anfitrite - Erro", JOptionPane.ERROR_MESSAGE);
    }

    public static int exibirMenu(String titulo, String[] opcoes) {
        return JOptionPane.showOptionDialog(
                null,
                titulo,
                "Anfitrite",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                opcoes,
                opcoes[0]
        );
    }

    public static int exibirMenuVertical(String titulo, String[] opcoes) {
        Object escolha = JOptionPane.showInputDialog(
                null,
                titulo,
                "Anfitrite",
                JOptionPane.PLAIN_MESSAGE,
                null,
                opcoes,
                opcoes[0]
        );

        if (escolha == null) {
            return -1;
        }

        int indice = -1;
        for (int i = 0; i < opcoes.length; i++) {
            if (opcoes[i].equals(escolha.toString())) {
                indice = i;
            }
        }
        return indice;
    }
}
