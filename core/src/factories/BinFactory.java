package factories;

import entities.Bin;
import entities.ItemCategory;

public interface BinFactory {
    Bin createBin(float x, float y, ItemCategory category);
}

