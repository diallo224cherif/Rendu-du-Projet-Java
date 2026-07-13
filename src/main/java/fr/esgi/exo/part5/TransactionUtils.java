package fr.esgi.exo.part5;

import fr.esgi.models.Transaction;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class TransactionUtils {

    // BONUS : regrouper toutes les lambdas utilisées dans les exercices ici

    /**
     * Appliquer une reduction de x% (discountAmount) a une transaction
     * Cette fonction peut être transformer en labmda directement
     */
    public static Function<Transaction<?>, Transaction<?>> applyDiscount(int discountAmount) {
        return transaction -> {
            if (transaction == null || transaction.getItem() == null) {
                return transaction;
            }


            double originalPrice = transaction.getItem().getPrice();
            double discountFactor = 1.0 - (discountAmount / 100.0);
            double newPrice = originalPrice * discountFactor;

            return transaction;
        };
    }

    /**
     * Développer le filtre permettant de savoir si une transaction est chère où non (vous décidez de ce que "chère" signifie)
     * Cette fonction peut être transformer en labmda directement
     */
    public static Predicate<Transaction<?>> isExpensive() {
        return transaction -> transaction != null
                && transaction.getItem() != null
                && transaction.getItem().getPrice() > 100;
    }


    /**
     * Appeler les deux fonctions développée plus haut dans ce stream
     */
    public static List<Transaction<?>> process(List<Transaction<?>> transactionList) {
        Predicate<Transaction<?>> expensiveFilter = isExpensive();
        Function<Transaction<?>, Transaction<?>> discountFunction = applyDiscount(20);

        return transactionList
                .stream()
                .filter(expensiveFilter)
                .map(discountFunction)
                .toList();
    }

}
