package fr.esgi;

import fr.esgi.models.Transaction;
import fr.esgi.exo.part1.FiltreEtTransformation;
import fr.esgi.exo.part2.AggregationEtStats;
import fr.esgi.exo.part3.TriEtTop;
import fr.esgi.exo.part4.Parallelisme;

import java.util.List;

import static fr.esgi.utils.TransactionGenerator.generateTransactions;

public class App {

    static void main() {

        List<Transaction<?>> transactionList = generateTransactions(1000000);


        // PARTIE 1
        FiltreEtTransformation.run(transactionList);

        // PARTIE 2
        AggregationEtStats.run(transactionList);

        // PARTIE 3
        TriEtTop.run(transactionList);

        // PARTIE 4
        Parallelisme.run(transactionList);
    }
}
