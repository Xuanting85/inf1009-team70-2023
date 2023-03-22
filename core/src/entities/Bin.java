package entities;

import com.badlogic.gdx.graphics.Texture;

public class Bin extends BaseEntity {
    private ItemCategory category;
    private Texture texture;

    public Bin(float x, float y, ItemCategory category, float width, float height, Texture texture) {
        super(x, y, width, height);
        this.category = category;
        this.texture = texture;
    }

    public ItemCategory getCategory() {
        return category;
    }

    public Texture getTexture() {
        return texture;
    }
}
