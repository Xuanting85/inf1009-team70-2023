package entities;

public class Bin extends BaseEntity {
    private ItemCategory category;

    public Bin(float x, float y, ItemCategory category, float height, float width) {
        super(x, y, width, height);
        this.category = category;
    }

    public ItemCategory getCategory() {
        return category;
    }
}

