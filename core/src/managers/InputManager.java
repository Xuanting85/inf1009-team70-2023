package managers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

import entities.BaseEntity;
import entities.Player;

public class InputManager {

    public static void processInput(Player player, float speed) {
        float x = player.getX();
        float y = player.getY();

        boolean isMoving = false;

        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            x -= speed;
            isMoving = true;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            x += speed;
            isMoving = true;
        }

        player.setX(x);
        player.setY(y);
        player.setMoving(isMoving);
    }

    public static void jump(BaseEntity entity, float jumpHeight) {
        float x = entity.getX();
        float y = entity.getY();

        y += jumpHeight * 2;
        entity.setX(x);
        entity.setY(y);
    }
}

