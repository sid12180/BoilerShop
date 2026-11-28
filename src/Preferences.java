/**
 * Decided to make a preferences class for additional preference options to be added to the application. Otherwise,
 * I would have needed to keep adding parameters to my rank function, which would have been more inefficient to do.
 */

public class Preferences {
    private double budget;
    private double minimumRating;

    public Preferences(double budget, double minimumRating) {
        this.budget = budget;
        this.minimumRating = minimumRating;
    }

    public Preferences(double minimumRating) {
        this.budget = -1;
        this.minimumRating = minimumRating;
    }

    public double getBudget() {
        return budget;
    }

    public double getMinimumRating() {
        return minimumRating;
    }

}