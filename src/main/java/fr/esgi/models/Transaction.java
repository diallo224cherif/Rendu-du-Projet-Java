package fr.esgi.models;


import java.time.LocalDateTime;

public class Transaction<T extends Purchasable> {

    private T item;
    private String userId;
    private LocalDateTime date;

    public Transaction(T item, String userId, LocalDateTime date) {
        this.item = item;
        this.userId = userId;
        this.date = date;
    }

    public Transaction() {}

    public T getItem() {
        return item;
    }

    public String getUserId() {
        return userId;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String toString() {
        return "Transaction{" +
                "item=" + item +
                ", userId='" + userId + '\'' +
                ", date=" + date +
                '}';
    }

    public T getProductId() {
        return null;
    }

    public T getPrice() {
        return null;
    }
}
