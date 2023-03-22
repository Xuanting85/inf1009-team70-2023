package entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public abstract class BaseItem extends BaseEntity implements Item {
    protected TextureRegion texture;
    protected float x, y, width, height;
    private boolean isDragging = false;

    public BaseItem(TextureRegion texture, float x, float y) {
        super(x, y, texture.getRegionWidth(), texture.getRegionHeight());
        this.texture = texture;
        this.x = x;
        this.y = y;
        this.width = texture.getRegionWidth();
        this.height = texture.getRegionHeight();
        
    }

    public boolean isMouseOver(float mouseX, float mouseY){
        boolean isMouseOver = boundingBox.contains(mouseX, mouseY);
        if (isMouseOver && Gdx.input.isButtonPressed(Input.Buttons.LEFT)){
            isDragging = true;
        }
        return isMouseOver;
    }
    @Override
    public void render(SpriteBatch batch) {
        batch.draw(texture, x, y);
    }

    public boolean isDraggable() {
        return isDraggable();
    }

    // Add other common logic for all item types
}
