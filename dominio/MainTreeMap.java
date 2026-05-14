package dominio;

import java.util.Comparator;
import java.util.Locale;
import java.util.Scanner;
import java.util.TreeMap;

import comparadores.AlunoComparatorMatricula;

public class MainTreeMap {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in).useLocale(Locale.US);
        TreeMap<String, Aluno> arvore = new TreeMap<>();
        int op = 0;

        while (op != 6) {
            System.out.println("GERENCIAMENTO DE ALUNOS (TreeMap)\n");
            System.out.println("1. Adicionar aluno");
            System.out.println("2. Pesquisar aluno");
            System.out.println("3. Remover aluno");
            System.out.println("4. Lista completa de alunos");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            op = s.nextInt();
            s.nextLine();

            switch (op) {
                case 1: {
                    System.out.print("Matricula: ");
                    String mat = s.nextLine();
                    System.out.print("Nome: ");
                    String nome = s.nextLine();
                    System.out.print("Nota: ");
                    double nota = s.nextDouble();
                    arvore.put(mat, new Aluno(nome, mat, nota));
                    System.out.println("Aluno adicionado com sucesso.");
                    break;
                }
                case 2:
                    System.out.print("Matricula: ");
                    String Pmat = s.nextLine();
                    Aluno result = arvore.get(Pmat);
                    if (result != null) {
                        System.out.println("Dados do aluno: " + result);
                    } else {
                        System.out.println("Matricula nao encontrada.");
                    }
                    break;

                case 3:
                    System.out.print("Entre com a matricula a ser deletada: ");
                    String Dmat = s.nextLine();
                    if (arvore.remove(Dmat) != null) {
                        System.out.println("Matricula deletada.");
                    } else {
                        System.out.println("A matricula nao foi encontrada.");
                    }
                    break;

                case 4:
                    System.out.println("******************************");
                    System.out.println("***LISTA COMPLETA DE ALUNOS***");
                    if (arvore.isEmpty()) {
                        System.out.println("Nenhum aluno matriculado.");
                    } else {
                        arvore.values().forEach(System.out::println);
                    }
                    System.out.println("******************************");
                    break;

                case 5:
                    System.out.println("Saindo...");
                    op = 6;
                    break;

                default:
                    System.out.println("Opcao inexistente.");
            }
        }
        s.close();
    }
}
