package entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;

public class NonRecyclableItem extends BaseItem implements Item {
    private float speed;
    private Rectangle boundingBox;
    private ItemType itemType;

    public NonRecyclableItem(float x, float y, ItemType itemType) {
        super(new TextureRegion(itemType.getTexture()), x, y);
        this.speed = 100;
        this.boundingBox = new Rectangle(x, y, getWidth(), getHeight());
        this.itemType = itemType;
    }
    
    @Override
    public TextureRegion getTextureRegion() {
        return texture;
    }

    @Override
    public float getX() {
        return x;
    }

    @Override
    public float getY() {
        return y;
    }

    @Override
    public void setX(float x) {
        this.x = x;
    }

    @Override
    public void setY(float y) {
        this.y = y;
    }

    @Override
    public void update(float delta) {
        float newY = getY() - speed * delta;
        setY(newY);
        boundingBox.setPosition(getX(), newY);
    }

    @Override
    public void render(SpriteBatch batch) {
        batch.draw(texture, x, y);
    }

    @Override
    public boolean checkCollision(Collidable other) {
        if (other instanceof Player) {
            Player player = (Player) other;
            return boundingBox.overlaps(player.getBoundingBox());
        }
        return false;
    }

    @Override
    public float getWidth() {
        return texture.getRegionWidth();
    }

    @Override
    public float getHeight() {
        return texture.getRegionHeight();
    }

    public float getSpeed() {
        return speed;
    }

    public void setSpeed(float speed) {
        this.speed = speed;
    }

    public Rectangle getBoundingBox() {
        return boundingBox;
    }

    @Override
    public Enum<ItemType> getItemType() {
        return itemType;
    }


    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void setTextureRegion(TextureRegion textureRegion) {
        this.texture = textureRegion;
    }

	@Override
	public void setItemType(ItemType itemType) {
		// TODO Auto-generated method stub
		
	}
}
