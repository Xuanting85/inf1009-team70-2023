package entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Actor;

public interface Item extends Collidable {
    TextureRegion getTextureRegion();
    float getX();
    float getY();
    float getWidth();
    float getHeight();
    void setX(float x);
    void setY(float y);
    void setSpeed(int speed);
    void setItemType(ItemType itemType);
    void setTextureRegion(TextureRegion textureRegion);
    void getTextureRegion(TextureRegion textureRegion);
    void update(float delta);
    void render(SpriteBatch batch);
    ItemType getItemType();
    ItemCategory getItemCategory();

}

