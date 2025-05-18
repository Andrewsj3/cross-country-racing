package seng201.team032.models;

/*
 * Interface for cars and tuning parts, mainly for the purpose for being able to buy and sell both easily
 */
public interface Item {
    double SELL_RATIO = 0.85;

    int getCost();

    default int getSellPrice() {
        return (int)(SELL_RATIO * getCost());
    }
}
