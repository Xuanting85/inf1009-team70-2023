package factories;

import com.badlogic.gdx.graphics.Texture;

import entities.Bin;
import entities.ItemCategory;

public class UniversalBinFactory extends BinFactory {
    @Override
    public Bin createBin(float x, float y, ItemCategory category, float width, float height, Texture texture) {
        return new Bin(x, y, category, width, height, texture);
    }
}
