package managers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

import entities.BaseEntity;

public class InputManager {

    public static void processInput(BaseEntity entity, float speed) {
        float x = entity.getX();
        float y = entity.getY();

        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            x -= speed;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            x += speed;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.UP)) {
            y += speed;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
            y -= speed;
        }

        entity.setX(x);
        entity.setY(y);
    }

    public static void jump(BaseEntity entity, float jumpHeight) {
        float x = entity.getX();
        float y = entity.getY();

        y += jumpHeight * 2;
        entity.setX(x);
        entity.setY(y);
    }
}

