package fr.esgi.exo.part1;

import fr.esgi.models.Category;
import fr.esgi.models.Transaction;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class FiltreEtTransformation {

    private static final Function<Transaction<?>, Double> toPrice =
            transaction -> transaction.getItem().getPrice();

    private static final Function<Transaction<?>, String> toFormattedString =
            transaction -> transaction.getUserId() + " -- " + transaction.getItem().getPrice() + " -- " + transaction.getItem().getPrice();

    private static final Predicate<Transaction<?>> byCategory =
            transaction -> transaction.getItem().getCategory() == Category.TECH;

    private static final Predicate<Transaction<?>> byPrice =
            transaction -> transaction.getItem().getPrice() > 100;


    public static void run(List<Transaction<?>> transactionList) {
        long start = System.currentTimeMillis();

        List<Transaction<?>> filteredTransaction = filterByCategoryAndPrice(transactionList);
        List<String> stringifiedTransaction = transformToString(transactionList);
        List<Double> transactionPrice = transformToPrice(transactionList);

        long end = System.currentTimeMillis();
        System.out.println("Temps partie 1 : " + (end - start) + " ms");
    }


    /**
     * Récupérer les transactions de la category TECH
     * Et de prix supérieur à 100;
     * NB : les prédicats peuvent être chainés avec .and()
     */
    private static List<Transaction<?>> filterByCategoryAndPrice(List<Transaction<?>> transactionList) {
        return transactionList.stream()
                .filter(byCategory.and(byPrice))
                .toList();
    }

    /**
     * Transformer les transactions en String
     * résultat attendu : "userID -- productId -- price"
     */
    private static List<String> transformToString(List<Transaction<?>> transactionList) {
        return transactionList.stream()
                .map(toFormattedString)
                .toList();
    }

    /**
     * Transformer les transactions pour les transformer en leur prix
     */
    private static List<Double> transformToPrice(List<Transaction<?>> transactionList) {
        return transactionList.stream()
                .map(toPrice)
                .toList();
    }
}
