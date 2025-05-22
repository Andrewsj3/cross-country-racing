package seng201.team032.models;

/**
 * Interface for cars and tuning parts, mainly for the purpose for being able to buy and sell both easily
 */
public interface Item {
    double SELL_RATIO = 0.85;

    /**
     * Gets the cost of the item
     *
     * @return the cost of the item in dollars
     */
    int cost();

    /**
     * Gets the sell price of the item as a ratio of its cost
     *
     * @return the sell price in dollars
     */
    default int getSellPrice() {
        return (int) (SELL_RATIO * cost());
    }
}
