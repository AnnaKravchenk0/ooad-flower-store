package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/** Wraps an item in decorative paper. */
public class PaperDecorator extends ItemDecorator {
    private static final double PAPER_PRICE = 13;

    public PaperDecorator(Item item) {
        super(item);
    }

    @Override
    public double getPrice() {
        return super.getPrice() + PAPER_PRICE;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", wrapped in paper";
    }
}
