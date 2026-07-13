package fr.esgi.exo.part2;

import fr.esgi.models.Category;
import fr.esgi.models.Transaction;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collectors;

public class AggregationEtStats {

    // Modifier ces fonctions pour l'utiliser dans les streams
    private static final Function<Transaction<?>, Category> groupByCategory =
            transaction -> transaction.getItem().getCategory();

    private static final ToDoubleFunction<Transaction<?>> getPrice =
            transaction -> transaction.getItem().getPrice();

    public static void run(List<Transaction<?>> transactionList) {
        long start = System.currentTimeMillis();

        Map<Category, List<Transaction<?>>> groupedTransactions = groupTransaction(transactionList);
        Map<Category, Double> averagePricePerCategory = averagePrice(transactionList);
        Map<Category, Long> transactionCountPerCategory = transactionPerCategory(transactionList);

        long end = System.currentTimeMillis();
        System.out.println("Temps partie 2 : " + (end - start) + " ms");
    }


    /**
     * Grouper les transactions par category
     */
    private static Map<Category, List<Transaction<?>>> groupTransaction(List<Transaction<?>> transactionList) {
        return transactionList.stream()
                .filter(t -> t.getItem() != null)
                .collect(Collectors.groupingBy(
                        t -> t.getItem().getCategory()
                ));
    }

    /**
     * Calculer le prix moyen par category
     */
    private static Map<Category, Double> averagePrice(List<Transaction<?>> transactionList) {
        return transactionList.stream()
                .collect(Collectors.groupingBy(
                        t -> t.getItem().getCategory(),
                        Collectors.averagingDouble(t -> t.getItem().getPrice())
                ));
    }

    /**
     * Compter le nombre de transaction par category
     */
    private static Map<Category, Long> transactionPerCategory(List<Transaction<?>> transactionList) {
        return transactionList.stream()
                .collect(Collectors.groupingBy(
                        t -> t.getItem().getCategory(),
                        Collectors.counting()
                ));
    }
}
