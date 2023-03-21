package factories;

import entities.Bin;
import entities.ItemCategory;

public class DonationBinFactory implements BinFactory {
    @Override
    public Bin createBin(float x, float y, ItemCategory category) {
        return new Bin(x, y, /* bin_width */, /* bin_height */, category);
    }
}

// Implement similar classes for E_Waste, NonRecyclable, and Recyclable

