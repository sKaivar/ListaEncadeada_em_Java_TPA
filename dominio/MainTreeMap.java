package dominio;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;
import java.util.TreeMap;

public class MainTreeMap {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in).useLocale(Locale.US);
        TreeMap<String, Aluno> arvore = new TreeMap<>(
            (k1, k2) -> {
                try {
                    return Integer.compare(Integer.parseInt(k1), Integer.parseInt(k2));
                } catch (NumberFormatException e) {
                    return k1.compareTo(k2);
                }
            }
        );
        int op = 0;

        while (op != 6) {
            System.out.println("GERENCIAMENTO DE ALUNOS (TreeMap)\n");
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
                    System.out.print("Digite o caminho do arquivo: ");
                    String arq = s.nextLine();
                    boolean leituraOk = true;

                    long inicio = System.nanoTime();
                    try (BufferedReader br = new BufferedReader(new FileReader(arq))) {
                        String linha;
                        while ((linha = br.readLine()) != null) {
                            String[] dados = linha.split(";");
                            if (dados.length == 3) {
                                String mat_tmp = dados[0].trim();
                                String nome = dados[1].trim(); String mat = mat_tmp;
                                double nota = Double.parseDouble(dados[2].trim());
                                arvore.put(mat, new Aluno(nome, mat, nota));
                            }
                        }
                    } catch (IOException e) {
                        System.out.println("Erro ao ler arquivo: " + e.getMessage());
                        leituraOk = false;
                    } catch (NumberFormatException e) {
                        System.out.println("Erro: Formato de nota invalido no arquivo.");
                        leituraOk = false;
                    }
                    long fim = System.nanoTime();

                    if (!leituraOk) break;

                    System.out.println("Arquivo carregado.");
                    System.out.println("Total de alunos: " + arvore.size());
                    System.out.println("Tempo total de leitura e insercao: " + (fim - inicio) + " ns");

                    if (!arvore.isEmpty()) {
                        String maiorChave = arvore.lastKey();

                        long iBuscaUlt = System.nanoTime();
                        arvore.get(maiorChave);
                        long fBuscaUlt = System.nanoTime();
                        System.out.println("Tempo para buscar o maior elemento: " + (fBuscaUlt - iBuscaUlt) + " ns");

                        String chaveInex = maiorChave + "Z";
                        long iBuscaInex = System.nanoTime();
                        arvore.get(chaveInex);
                        long fBuscaInex = System.nanoTime();
                        System.out.println("Tempo para buscar elemento inexistente: " + (fBuscaInex - iBuscaInex) + " ns");

                        long iRemover = System.nanoTime();
                        arvore.remove(maiorChave);
                        long fRemover = System.nanoTime();
                        System.out.println("Tempo para remover o maior elemento: " + (fRemover - iRemover) + " ns");

                        long iSize = System.nanoTime();
                        int qtd = arvore.size();
                        long fSize = System.nanoTime();
                        System.out.println("Quantidade de alunos: " + qtd);
                        System.out.println("Tempo para exibir quantidade: " + (fSize - iSize) + " ns");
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
