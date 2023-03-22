package entities;

import com.badlogic.gdx.math.Rectangle;

public abstract class BaseEntity implements Collidable {
    protected float x, y, width, height;
    protected Rectangle boundingBox;

    public BaseEntity(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.boundingBox = new Rectangle(x, y, width, height);
    }

    @Override
    public boolean checkCollision(Collidable other) {
        return this.boundingBox.overlaps(other.getBoundingBox());
    }

    public Rectangle getBoundingBox() {
        return boundingBox;
    }

    public float getX() {
        return x;
    }

    public void setX(float x) {
        this.x = x;
        this.boundingBox.setX(x);
    }

    public float getY() {
        return y;
    }

    public void setY(float y) {
        this.y = y;
        this.boundingBox.setY(y);
    }

    public float getWidth() {
        return width;
    }

    public void setWidth(float width) {
        this.width = width;
        this.boundingBox.setWidth(width);
    }

    public float getHeight() {
        return height;
    }
    
    

    public void setHeight(float height) {
        this.height = height;
        this.boundingBox.setHeight(height);
    }
}
