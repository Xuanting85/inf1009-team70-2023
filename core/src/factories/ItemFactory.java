package factories;

// Abstract Factory Interface
public interface ItemFactory {
    Item createItem(float x, float y);
}

// Concrete Factories
public class DonationItemFactory implements ItemFactory {
    @Override
    public Item createItem(float x, float y) {
        // Implement the creation of donation items here
    }
}

public class EWasteItemFactory implements ItemFactory {
    @Override
    public Item createItem(float x, float y) {
        // Implement the creation of e-waste items here
    }
}

public class NonRecyclableItemFactory implements ItemFactory {
    @Override
    public Item createItem(float x, float y) {
        // Implement the creation of non-recyclable items here
    }
}

public class RecyclableItemFactory implements ItemFactory {
    @Override
    public Item createItem(float x, float y) {
        // Implement the creation of recyclable items here
    }
}