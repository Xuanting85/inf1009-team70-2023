package factories;

import com.badlogic.gdx.graphics.Texture;

import entities.Bin;
import entities.ItemCategory;

public abstract class BinFactory {
    public abstract Bin createBin(float x, float y, ItemCategory category, float width, float height, Texture texture);
}
