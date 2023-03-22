package entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public abstract class BaseItem extends BaseEntity implements Item {
    protected TextureRegion texture;
    protected float x, y, width, height;

    public BaseItem(TextureRegion texture, float x, float y) {
        super(x, y, texture.getRegionWidth(), texture.getRegionHeight());
        this.texture = texture;
        this.x = x;
        this.y = y;
        this.width = texture.getRegionWidth();
        this.height = texture.getRegionHeight();
        
    }

    @Override
    public void render(SpriteBatch batch) {
        batch.draw(texture, x, y);
    }

    // Add other common logic for all item types
}
