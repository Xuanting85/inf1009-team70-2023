package entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;

public class Bin extends BaseEntity implements Item {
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

    public void setCategory(ItemCategory category) {
        this.category = category;
    }

    public TextureRegion getTextureRegion() {
        return texture;
    }

    public void setTextureRegion(TextureRegion textureRegion) {
        this.texture = textureRegion;
    }

    @Override
    public void update(float delta) {
        // Bin does not move or change
    }

    @Override
    public void render(SpriteBatch batch) {
        batch.draw(texture, getX(), getY(), getWidth(), getHeight());
    }

    public boolean checkCollision(Item item) {
        if (item.getItemType() instanceof ItemType) {
            ItemType itemType = (ItemType) item.getItemType();
            if (itemType.getCategory() == this.category) {
                Rectangle itemBoundingBox = item.getBoundingBox();
                return itemBoundingBox.overlaps(getBoundingBox());
            }
        }
        return false;
    }


    @Override
    public ItemType getItemType() {
        // Bin is not an item
        return null;
    }

    @Override
    public void setPosition(float x, float y) {

    }

    @Override
    public void setItemType(ItemType itemType) {
        // Bin is not an item
    }

    @Override
    public float getWidth() {
        return texture.getRegionWidth();
    }

    @Override
    public float getHeight() {
        return texture.getRegionHeight();
    }

	@Override
	public void setSpeed(int speed) {
		// TODO Auto-generated method stub
		
	}
}
