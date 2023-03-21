package entities;

import com.badlogic.gdx.math.Rectangle;

public interface Collidable {
    boolean checkCollision(Collidable other);
    Rectangle getBoundingBox();
}

