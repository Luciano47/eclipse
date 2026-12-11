/**
 * EclipseIde - atalhos e dicas da IDE Eclipse + exemplo simples de POO.
 *
 * Como rodar:
 *   javac EclipseIde.java
 *   java EclipseIde
 */
import java.util.ArrayList;
import java.util.List;

public class EclipseIde {

    /** Um atalho do Eclipse: combinacao de teclas + o que ele faz. */
    static class Atalho {
        private final String teclas;
        private final String descricao;

        Atalho(String teclas, String descricao) {
            this.teclas = teclas;
            this.descricao = descricao;
        }

        String getTeclas() { return teclas; }
        String getDescricao() { return descricao; }

        @Override
        public String toString() {
            return String.format("%-22s %s", teclas, descricao);
        }
    }

    /** Exemplo de POO: um projeto Java dentro do Eclipse. */
    static class Projeto {
        private final String nome;
        private final List<String> classes = new ArrayList<>();

        Projeto(String nome) { this.nome = nome; }

        void adicionarClasse(String classe) { classes.add(classe); }

        int totalClasses() { return classes.size(); }

        String resumo() {
            return nome + " (" + classes.size() + " classes: "
                    + String.join(", ", classes) + ")";
        }
    }

    static List<Atalho> atalhosEssenciais() {
        List<Atalho> lista = new ArrayList<>();
        lista.add(new Atalho("Ctrl + Espaco", "Autocompletar codigo"));
        lista.add(new Atalho("Ctrl + Shift + O", "Organizar os imports"));
        lista.add(new Atalho("Ctrl + Shift + F", "Formatar o codigo"));
        lista.add(new Atalho("Ctrl + 1", "Correcao rapida (quick fix)"));
        lista.add(new Atalho("Ctrl + F11", "Executar o programa"));
        lista.add(new Atalho("F11", "Executar em modo debug"));
        lista.add(new Atalho("Ctrl + Shift + R", "Abrir um arquivo pelo nome"));
        lista.add(new Atalho("Alt + Shift + R", "Renomear variavel/classe"));
        lista.add(new Atalho("Ctrl + /", "Comentar/descomentar linhas"));
        lista.add(new Atalho("Ctrl + D", "Apagar a linha atual"));
        return lista;
    }

    static Atalho buscar(List<Atalho> atalhos, String termo) {
        String busca = termo.toLowerCase();
        for (Atalho a : atalhos) {
            if (a.getTeclas().toLowerCase().contains(busca)
                    || a.getDescricao().toLowerCase().contains(busca)) {
                return a;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        System.out.println("=== Eclipse IDE: atalhos essenciais ===");
        List<Atalho> atalhos = atalhosEssenciais();
        for (Atalho a : atalhos) {
            System.out.println("  " + a);
        }

        System.out.println();
        System.out.println("Busca por 'formatar': " + buscar(atalhos, "formatar"));
        System.out.println("Busca por 'debug':    " + buscar(atalhos, "debug"));

        System.out.println();
        System.out.println("=== Exemplo de POO: projeto no Eclipse ===");
        Projeto projeto = new Projeto("meu-projeto");
        projeto.adicionarClasse("Main");
        projeto.adicionarClasse("Aluno");
        projeto.adicionarClasse("Turma");
        System.out.println("  " + projeto.resumo());

        // autoteste
        boolean ok = atalhos.size() == 10
                && buscar(atalhos, "formatar") != null
                && buscar(atalhos, "xyz-nao-existe") == null
                && projeto.totalClasses() == 3;
        System.out.println();
        System.out.println(ok ? "TESTE OK" : "TESTE FALHOU");
        if (!ok) {
            System.exit(1);
        }
    }
}
