package dominio;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class GeradorDegenerado {

    private static final String[] NOMES = {
        "Ana Silva", "Bruno Costa", "Carla Souza", "Diego Lima", "Elena Rocha",
        "Fabio Martins", "Gabi Nunes", "Hugo Alves", "Iris Melo", "Jonas Faria"
    };

    public static void gerar(int quantidade, String caminho) throws IOException {
        int digitos = String.valueOf(quantidade).length();
        String fmt = "%0" + digitos + "d";
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminho))) {
            for (int i = 1; i <= quantidade; i++) {
                String nome = NOMES[i % NOMES.length];
                String mat  = String.format(fmt, i);
                double nota = Math.round((3.0 + (i % 70) / 10.0) * 100.0) / 100.0;
                bw.write(mat + ";" + nome + ";" + nota);
                bw.newLine();
            }
        }
        System.out.println("Gerado: " + caminho + " (" + quantidade + " registros)");
    }

    public static void main(String[] args) throws IOException {
        gerar(50000, "alunos50k_deg.txt");
        gerar(100000, "alunos100k_deg.txt");
        gerar(200000, "alunos200k_deg.txt");
        gerar(400000, "alunos400k_deg.txt");
    }
}
