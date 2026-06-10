package comparadores;

import dominio.Aluno;
import java.util.Comparator;

public class AlunoComparatorMatricula implements Comparator<Aluno> {
    @Override
    public int compare(Aluno a1, Aluno a2) {
        try {
            int n1 = Integer.parseInt(a1.getMat().trim());
            int n2 = Integer.parseInt(a2.getMat().trim());
            return Integer.compare(n1, n2);
        } catch (NumberFormatException e) {
            return a1.getMat().compareTo(a2.getMat());
        }
    }
}