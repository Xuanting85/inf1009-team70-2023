package factories;

import com.badlogic.gdx.math.MathUtils;

import entities.Bin;
import entities.DonationItem;
import entities.Item;
import entities.ItemType;
import entities.ItemCategory;

public class DonationItemFactory implements ItemFactory {
    @Override
    public Item createItem(float x, float y, ItemType itemType) {
        ItemType[] donationItems = ItemType.getDonationItems();
        int randomIndex = MathUtils.random(donationItems.length - 1);
        itemType = donationItems[randomIndex];
        return new DonationItem(x, y, itemType);
    }

    }


