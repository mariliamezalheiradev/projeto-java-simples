import java.util.ArrayList;
import java.util.Scanner;

/*
  Sistema de Chamados de Suporte
*/
public class projetoChamados {

    static Scanner scanner = new Scanner(System.in);

    // Cada informacao do chamado fica numa lista separada, na mesma posicao (indice)
    static ArrayList<String> titulos = new ArrayList<>();
    static ArrayList<String> descricoes = new ArrayList<>();
    static ArrayList<String> prioridades = new ArrayList<>(); // Baixa, Media, Alta
    static ArrayList<String> status = new ArrayList<>();       // Aberto, Em andamento, Fechado

    /* arrays para armazenar os dados dos chamados (CRUD) */
    public static void main(String[] args) {
        int opcao;
        do {
            mostrarMenu();
            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    abrirChamado();
                    break;
                case 2:
                    listarChamados();
                    break;
                case 3:
                    buscarChamado();
                    break;
                case 4:
                    atualizarStatus();
                    break;
                case 5:
                    removerChamado();
                    break;
                case 6:
                    relatorioChamados();
                    break;
                case 7:
                    System.out.println("Encerrando o programa. Ate mais!");
                    break;
                default:
                    System.out.println("\nOpcao invalida. Tente novamente.\n");
            }
        } while (opcao != 7);
    }

    /* mostra o menu principal */
    static void mostrarMenu() {
        System.out.println("===== SISTEMA DE CHAMADOS DE SUPORTE =====");
        System.out.println("1 - Abrir chamado");
        System.out.println("2 - Listar chamados");
        System.out.println("3 - Buscar chamado por titulo");
        System.out.println("4 - Atualizar status do chamado");
        System.out.println("5 - Remover chamado");
        System.out.println("6 - Relatorio de chamados");
        System.out.println("7 - Sair");
        System.out.print("Escolha uma opcao: ");
    }

    static int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1; // opcao invalida, cai no default do switch
        }
    }

    /* cria um novo chamado */
    static void abrirChamado() {
        System.out.print("Titulo do chamado: ");
        String titulo = scanner.nextLine();

        System.out.print("Descricao do problema: ");
        String descricao = scanner.nextLine();

        String prioridade = lerPrioridade();

        titulos.add(titulo);
        descricoes.add(descricao);
        prioridades.add(prioridade);
        status.add("Aberto");

        System.out.println("\nChamado '" + titulo + "' aberto com sucesso!\n");
    }

    /* lê a prioridade do chamado */
    static String lerPrioridade() {
        System.out.println("Prioridade:");
        System.out.println("1 - Baixa");
        System.out.println("2 - Media");
        System.out.println("3 - Alta");
        System.out.print("Escolha: ");
        String opcao = scanner.nextLine();

        switch (opcao) {
            case "1":
                return "Baixa";
            case "3":
                return "Alta";
            default:
                return "Media"; // valor padrao caso digite algo invalido
        }
    }

    /* lista todos os chamados */
    static void listarChamados() {
        if (titulos.isEmpty()) {
            System.out.println("\nNenhum chamado cadastrado ainda.\n");
            return;
        }

        System.out.println("\n--- Lista de Chamados ---");
        for (int i = 0; i < titulos.size(); i++) {
            imprimirChamado(i);
        }
        System.out.println("-------------------------\n");
    }

    /* busca um chamado por titulo */
    static void buscarChamado() {
        System.out.print("Digite o titulo (ou parte do titulo): ");
        String busca = scanner.nextLine().toLowerCase();

        boolean encontrou = false;
        System.out.println("\n--- Resultado da Busca ---");
        for (int i = 0; i < titulos.size(); i++) {
            if (titulos.get(i).toLowerCase().contains(busca)) {
                imprimirChamado(i);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum chamado encontrado com esse titulo.");
        }
        System.out.println("--------------------------\n");
    }

    /* atualiza o status de um chamado */
    static void atualizarStatus() {
        System.out.print("Digite o numero do chamado (posicao mostrada na listagem): ");
        int indice = Integer.parseInt(scanner.nextLine()) - 1;

        if (indice < 0 || indice >= titulos.size()) {
            System.out.println("\nChamado nao encontrado.\n");
            return;
        }

        System.out.println("Novo status:");
        System.out.println("1 - Aberto");
        System.out.println("2 - Em andamento");
        System.out.println("3 - Fechado");
        System.out.print("Escolha: ");
        String opcao = scanner.nextLine();

        String novoStatus;
        switch (opcao) {
            case "2":
                novoStatus = "Em andamento";
                break;
            case "3":
                novoStatus = "Fechado";
                break;
            default:
                novoStatus = "Aberto";
        }

        status.set(indice, novoStatus);
        System.out.println("\nStatus atualizado para '" + novoStatus + "'!\n");
    }

    /* remove um chamado */
    static void removerChamado() {
        System.out.print("Digite o numero do chamado (posicao mostrada na listagem): ");
        int indice = Integer.parseInt(scanner.nextLine()) - 1;

        if (indice < 0 || indice >= titulos.size()) {
            System.out.println("\nChamado nao encontrado.\n");
            return;
        }

        String tituloRemovido = titulos.get(indice);
        titulos.remove(indice);
        descricoes.remove(indice);
        prioridades.remove(indice);
        status.remove(indice);

        System.out.println("\nChamado '" + tituloRemovido + "' removido com sucesso!\n");
    }

    /* gera um relatorio dos chamados */
    static void relatorioChamados() {
        if (titulos.isEmpty()) {
            System.out.println("\nNenhum chamado cadastrado ainda.\n");
            return;
        }
        /* conta os chamados por status e prioridade */

        int abertos = 0, emAndamento = 0, fechados = 0;
        int prioridadeAlta = 0, prioridadeMedia = 0, prioridadeBaixa = 0;

        for (int i = 0; i < titulos.size(); i++) {
            switch (status.get(i)) {
                case "Aberto":
                    abertos++;
                    break;
                case "Em andamento":
                    emAndamento++;
                    break;
                case "Fechado":
                    fechados++;
                    break;
            }

            switch (prioridades.get(i)) {
                case "Alta":
                    prioridadeAlta++;
                    break;
                case "Baixa":
                    prioridadeBaixa++;
                    break;
                default:
                    prioridadeMedia++;
            }
        }

        /* imprime o relatorio */
        System.out.println("\n--- Relatorio de Chamados ---");
        System.out.println("Total de chamados: " + titulos.size());
        System.out.println("Abertos: " + abertos);
        System.out.println("Em andamento: " + emAndamento);
        System.out.println("Fechados: " + fechados);
        System.out.println("Prioridade Alta: " + prioridadeAlta);
        System.out.println("Prioridade Media: " + prioridadeMedia);
        System.out.println("Prioridade Baixa: " + prioridadeBaixa);
        System.out.println("-----------------------------\n");
    }

    /* é um metodo auxiliar para imprimir um chamado pelo indice */
    static void imprimirChamado(int i) {
        int numero = i + 1;
        System.out.printf("%d - Titulo: %s | Prioridade: %s | Status: %s%n     Descricao: %s%n",
                numero, titulos.get(i), prioridades.get(i), status.get(i), descricoes.get(i));
    }
}