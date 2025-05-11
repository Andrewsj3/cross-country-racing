package seng201.team032.models;

/*
 * Subject to change
 */
public interface Item {
    double SELL_RATIO = 0.85;

    int getCost();

    default int getSellPrice() {
        return (int)(SELL_RATIO * getCost());
    }
}
