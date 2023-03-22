package entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public interface Item extends Collidable {
    Texture getTextureRegion();
    float getX();
    float getY();
    float getWidth();
    float getHeight();
    void setX(float x);
    void setY(float y);
    void setSpeed(int speed);
    void setItemType(ItemType itemType);
    void setTextureRegion(TextureRegion textureRegion);
    void update(float delta);
    void render(SpriteBatch batch);
    Enum<ItemType> getItemType();
    void setPosition(float v, float v1);

}

