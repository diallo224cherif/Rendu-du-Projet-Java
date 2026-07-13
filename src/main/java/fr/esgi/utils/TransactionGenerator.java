package fr.esgi.utils;

import fr.esgi.models.Category;
import fr.esgi.models.Product;
import fr.esgi.models.Transaction;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class TransactionGenerator {

    private static final Category[] CATEGORIES = Category.values();

    public static List<Transaction<?>> generateTransactions(int size) {

        List<Transaction<?>> transactions = new ArrayList<>();

        for (int i = 0; i < size; i++) {

            Category category = CATEGORIES[ThreadLocalRandom.current().nextInt(CATEGORIES.length)];

            double price = ThreadLocalRandom.current().nextDouble(5, 1000);

            Product product = new Product("P-" + i, price, category);

            String userId = "U-" + ThreadLocalRandom.current().nextInt(1, 1000);

            LocalDateTime date = LocalDateTime.now().minusDays(ThreadLocalRandom.current().nextInt(0, 60));

            Transaction<Product> transaction = new Transaction<>(product, userId, date);

            transactions.add(transaction);
        }

        return transactions;
    }
}
