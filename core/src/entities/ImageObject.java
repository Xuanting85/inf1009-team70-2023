package entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;

import collision.Collidable;
import collision.NonCollidable;

import java.awt.*;

public class ImageObject {

    private Image image;
    private int x;
    private int y;

    public ImageObject(String imagePath, int x, int y){
        this.image = Toolkit.getDefaultToolkit().getImage(getClass().getResource(imagePath));
        this.x = x;
        this.y = y;
    }
}
