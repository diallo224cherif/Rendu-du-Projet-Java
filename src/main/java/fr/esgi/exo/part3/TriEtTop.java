package fr.esgi.exo.part3;

import fr.esgi.models.Transaction;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class TriEtTop {

    // Modifier ces Comparator et les utiliser dans les stream
    private static final Comparator<Transaction<?>> croissantComparator =
            (t1, t2) -> Double.compare(t1.getItem().getPrice(), t2.getItem().getPrice());

    private static final Comparator<Transaction<?>> decroissantComparator =
            (t1, t2) -> Double.compare(t2.getItem().getPrice(), t1.getItem().getPrice());


    public static void run(List<Transaction<?>> transactionList) {
        long start = System.currentTimeMillis();

        List<Transaction<?>> sortedByPrice = sortedByPrice(transactionList);
        List<Transaction<?>> top10Transaction = top10Transaction(transactionList);
        Optional<Transaction<?>> mostExpensiveTransaction = mostExpensiveTransaction(transactionList);
        long end = System.currentTimeMillis();
        System.out.println("Temps partie 3 : " + (end - start) + " ms");
    }

    /**
     * Trier les transactions par prix décroissant
     */
    private static List<Transaction<?>> sortedByPrice(List<Transaction<?>> transactionList) {
        return  transactionList.stream()
                .filter(t -> t.getItem() != null)
                .sorted(croissantComparator)
                .toList();
    }

    /**
     * Récupérer les transactions les plus chères
     */
    private static List<Transaction<?>> top10Transaction(List<Transaction<?>> transactionList) {
        return transactionList.stream()
                .filter(t -> t.getItem() != null)
                .sorted(decroissantComparator)
                .limit(10)
                .toList();
    }

    /**
     * Récupérer la transaction la plus chere
     */
    private static Optional<Transaction<?>> mostExpensiveTransaction(List<Transaction<?>> transactionList) {
        return transactionList.stream()
                .filter(t -> t.getItem() != null)
                .max(croissantComparator);
    }
}
