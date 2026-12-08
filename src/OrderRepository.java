public interface OrderRepository {
    // Stores the order. Saving an order with an existing id replaces it.
    void save(Order order);

    // Returns the stored order with that id, or null if it does not exist.
    Order find(String id);
}
