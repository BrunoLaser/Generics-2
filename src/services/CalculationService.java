package services;

import java.util.List;

/**
 * Fornece serviços de cálculo genéricos para coleções.
 * Esta classe contém métodos utilitários que podem operar em diferentes tipos
 * de dados.
 */
public class CalculationService {

    /**
     * Encontra o maior elemento em uma lista.
     * <p>
     * Este é um método genérico que funciona para qualquer tipo {@code T} que
     * implemente a interface {@link Comparable}. Isso garante que os objetos
     * da lista possam ser comparados entre si.
     *
     * @param <T>  O tipo dos elementos na lista, que deve ser comparável.
     * @param list A lista de elementos da qual o máximo será extraído.
     * @return O maior elemento da lista.
     * @throws IllegalStateException se a lista estiver vazia.
     */
    public static <T extends Comparable<T>> T max(List<T> list) {
        if (list.isEmpty()) {
            throw new IllegalStateException("List can't be empty");
        }
        T max = list.get(0);
        for (T item : list) {
            if (item.compareTo(max) > 0) {
                max = item;
            }
        }
        return max;
    }

}
