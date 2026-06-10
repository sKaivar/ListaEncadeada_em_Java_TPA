package dominio;

import arvorebinaria.ArvoreAVL;
import arvorebinaria.ArvoreBinaria;
import colecao.IColecao;
import comparadores.AlunoComparatorMatricula;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Comparator;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in).useLocale(Locale.US);
        Comparator<Aluno> comparator = new AlunoComparatorMatricula();

        System.out.println("Escolha o tipo de arvore:");
        System.out.println("1. Arvore Binaria (BST)");
        System.out.println("2. Arvore AVL");
        System.out.print("Opcao: ");

        IColecao<Aluno> colecao = null;
        int tipo = 0;
        try {
            tipo = s.nextInt();
        } catch (java.util.InputMismatchException e) {
            s.nextLine();
        }
        s.nextLine();

        if (tipo == 2) {
            colecao = new ArvoreAVL<>(comparator);
            System.out.println("Usando Arvore AVL.\n");
        }
        if (tipo == 1) {
            colecao = new ArvoreBinaria<>(comparator);
            System.out.println("Usando Arvore Binaria (BST).\n");
        }
        if (tipo != 1 && tipo != 2) {
            System.out.println("Erro. Digite um número válido.\n");
            s.close();
            return;
        }

        int op = 0;
        while (op != 6) {
            System.out.println("GERENCIAMENTO DE ALUNOS\n");
            System.out.println("1. Adicionar aluno");
            System.out.println("2. Pesquisar aluno");
            System.out.println("3. Remover aluno");
            System.out.println("4. Lista completa de alunos");
            System.out.println("5. Injetar lista de alunos");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opcao: ");

            try {
                op = s.nextInt();
            } catch (java.util.InputMismatchException e) {
                s.nextLine();
                System.out.println("Opcao invalida.");
                continue;
            }
            s.nextLine();

            switch (op) {
                case 1: {
                    System.out.print("Matricula: ");
                    String mat = s.nextLine();
                    System.out.print("Nome: ");
                    String nome = s.nextLine();
                    System.out.print("Nota: ");
                    double nota = s.nextDouble();
                    s.nextLine();
                    if (colecao != null) {
                        colecao.adicionar(new Aluno(nome, mat, nota));
                        System.out.println("Aluno adicionado com sucesso.");
                    } else {
                        System.out.println("Erro: colecao nao inicializada.");
                    }
                    break;
                }
                case 2:
                    System.out.print("Matricula: ");
                    String Pmat = s.nextLine();
                    if (colecao != null) {
                        Aluno result = colecao.pesquisar(new Aluno("", Pmat, 0.0));
                        if (result != null) {
                            System.out.println("Dados do aluno: " + result);
                        } else {
                            System.out.println("Matricula nao encontrada.");
                        }
                    } else {
                        System.out.println("Erro: colecao nao inicializada.");
                    }
                    break;

                case 3:
                    System.out.print("Entre com a matricula a ser deletada: ");
                    String Dmat = s.nextLine();
                    if (colecao != null) {
                        if (colecao.remover(new Aluno("", Dmat, 0.0))) {
                            System.out.println("Matricula deletada.");
                        } else {
                            System.out.println("A matricula nao foi encontrada.");
                        }
                    } else {
                        System.out.println("Erro: colecao nao inicializada.");
                    }
                    break;

                case 4:
                    System.out.println("******************************");
                    System.out.println("***LISTA COMPLETA DE ALUNOS***");
                    if (colecao.quantidadeNos() == 0 || colecao == null) {
                        System.out.println("Nenhum aluno matriculado.");
                    } else {
                        System.out.println(colecao.toString());
                    }
                    System.out.println("******************************");
                    break;

                case 5:
                    System.out.print("Digite o caminho do arquivo: ");
                    String arq = s.nextLine();

                    long inicio = System.nanoTime();

                    try (BufferedReader br = new BufferedReader(new FileReader(arq))) {
                        String linha;
                        while ((linha = br.readLine()) != null) {
                            String[] dados = linha.split(";");
                            if (dados.length == 3) {
                                String mat = dados[0].trim();
                                String nome = dados[1].trim();
                                double nota = Double.parseDouble(dados[2].trim());
                                colecao.adicionar(new Aluno(nome, mat, nota));
                            }
                        }
                    long fim = System.nanoTime();
                    System.out.println("Arquivo carregado.");
                    System.out.println("Total de alunos: " + colecao.quantidadeNos());
                    System.out.println("Tempo: " + (fim - inicio) + " ns");
                    } catch (IOException e) {
                        System.out.println("Erro ao ler arquivo: " + e.getMessage());
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Erro: Formato de nota invalido no arquivo.");
                        break;
                    }

                    ArvoreBinaria<Aluno> arvore = (ArvoreBinaria<Aluno>) colecao;
                    Aluno folha = arvore.folhaMaisDistante();

                    if (folha != null) {
                        long IBuscaUlt = System.nanoTime();
                        colecao.pesquisar(folha);
                        long FBuscaUlt = System.nanoTime();
                        System.out.println("Tempo para buscar a folha mais distante: " + (FBuscaUlt - IBuscaUlt) + " ns");

                        Aluno nexist = new Aluno("", folha.getMat() + "Z", 0.0);
                        long IBuscaInex = System.nanoTime();
                        colecao.pesquisar(nexist);
                        long FBuscaInex = System.nanoTime();
                        System.out.println("Tempo para buscar elemento inexistente: " + (FBuscaInex - IBuscaInex) + " ns");

                        long IRemoverUlt = System.nanoTime();
                        colecao.remover(folha);
                        long FRemoverUlt = System.nanoTime();
                        System.out.println("Tempo para remover a folha mais distante: " + (FRemoverUlt - IRemoverUlt) + " ns");

                        long IQuant = System.nanoTime();
                        int qtd = colecao.quantidadeNos();
                        long FQuant = System.nanoTime();
                        System.out.println("Quantidade de nos: " + qtd);
                        System.out.println("Tempo para exibir quantidade de nos: " + (FQuant - IQuant) + " ns");
                    }
                    System.out.println("********************************************");
                    break;

                case 6:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opcao inexistente.");
            }
        }
        s.close();
    }
}
