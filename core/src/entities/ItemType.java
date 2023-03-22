package entities;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.badlogic.gdx.graphics.Texture;

public enum ItemType {
    // Donations
    CLOTHES(new Texture("collectables/donations/clothes.png"), ItemCategory.DONATION, 64, 64),
    STATIONERY(new Texture("collectables/donations/stationery.png"), ItemCategory.DONATION, 64, 64),
    TOYS(new Texture("collectables/donations/toys.png"), ItemCategory.DONATION, 64, 64),

    // e-Waste
    KEYBOARD(new Texture("collectables/eWaste/keyboard.png"), ItemCategory.E_WASTE, 64, 64),
    LIGHT_BULB(new Texture("collectables/eWaste/lightBulb.png"), ItemCategory.E_WASTE, 64, 64),
    MOBILE(new Texture("collectables/eWaste/mobile.png"), ItemCategory.E_WASTE, 64, 64),

    // Non-Recyclables
    BANANA_SKIN(new Texture("collectables/nonRecyclables/bananaSkin.png"), ItemCategory.NON_RECYCLABLE, 64, 64),
    CASSETTE(new Texture("collectables/nonRecyclables/cassette.png"), ItemCategory.NON_RECYCLABLE, 64, 64),
    ORANGE_SKIN(new Texture("collectables/nonRecyclables/orangeSkin.png"), ItemCategory.NON_RECYCLABLE, 64, 64),
    PAPER_DISPOSABLES(new Texture("collectables/nonRecyclables/paperDisposables.png"), ItemCategory.NON_RECYCLABLE, 64, 64),
    PLASTIC_CROCKERY(new Texture("collectables/nonRecyclables/plasticCrockery.png"), ItemCategory.NON_RECYCLABLE, 64, 64),
    STAINED_FOOD_CONTAINER(new Texture("collectables/nonRecyclables/stainedFoodContainer.png"), ItemCategory.NON_RECYCLABLE, 64, 64),
    STYROFOAM(new Texture("collectables/nonRecyclables/styrofoam.png"), ItemCategory.NON_RECYCLABLE, 64, 64),
    WOODEN_CHOPSTICKS(new Texture("collectables/nonRecyclables/woodenChopsticks.png"), ItemCategory.NON_RECYCLABLE, 64, 64),

    // Recyclables
    CARDBOX(new Texture("collectables/recyclables/cardbox.png"), ItemCategory.RECYCLABLE, 64, 64),
    CD(new Texture("collectables/recyclables/cd.png"), ItemCategory.RECYCLABLE, 64, 64),
    DRINK_CARTON(new Texture("collectables/recyclables/drinkCarton.png"), ItemCategory.RECYCLABLE, 64, 64),
    GLASS_BOTTLE(new Texture("collectables/recyclables/glassBottle.png"), ItemCategory.RECYCLABLE, 64, 64),
    METAL_TIN(new Texture("collectables/recyclables/metalTin.png"), ItemCategory.RECYCLABLE, 64, 64),
    NEWSPAPER(new Texture("collectables/recyclables/newspaper.png"), ItemCategory.RECYCLABLE, 64, 64),
    PAINT_CAN(new Texture("collectables/recyclables/paintCan.png"), ItemCategory.RECYCLABLE, 64, 64),
    PAPER(new Texture("collectables/recyclables/paper.png"), ItemCategory.RECYCLABLE, 64, 64),
    PLASTIC_BOTTLE(new Texture("collectables/recyclables/plasticBottle.png"), ItemCategory.RECYCLABLE, 64, 64),
    ZIPLOCK_BAG(new Texture("collectables/recyclables/ziplockBag.png"), ItemCategory.RECYCLABLE, 64, 64),
    
//    // Bins
//    NONRECYCLABLEBIN(new Texture("images/ground/nonrecyclablebin.png"), ItemCategory.NON_RECYCLABLE, 64, 64),
//    RECYCLABLEBIN(new Texture("images/ground/recyclablebin.png"), ItemCategory.RECYCLABLE, 64, 64),
//    EWASTEBIN(new Texture("images/ground/ewastebin.png"), ItemCategory.E_WASTE, 64, 64),
//    DONATIONBIN(new Texture("images/ground/donationbin.png"), ItemCategory.D, 64, 64),
    ;

    private final Texture texture;
    private final ItemCategory category;
    private final int width;
    private final int height;

    ItemType(Texture texture, ItemCategory category, int width, int height) {
        this.texture = texture;
        this.category = category;
        this.width = width;
        this.height = height;
    }

    public Texture getTexture() {
        return texture;
    }

    public ItemCategory getCategory() {
        return category;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
    
    public static ItemType[] getDonationItems() {
        return getItemsByCategory(ItemCategory.DONATION);
    }
    
    public static ItemType[] getEWasteItems() {
        return getItemsByCategory(ItemCategory.E_WASTE);
    }
    
    public static ItemType[] getNonRecyclableItems() {
        return getItemsByCategory(ItemCategory.NON_RECYCLABLE);
    }
    
    public static ItemType[] getRecyclableItems() {
        return getItemsByCategory(ItemCategory.RECYCLABLE);
    }

    private static ItemType[] getItemsByCategory(ItemCategory category) {
        List<ItemType> items = new ArrayList<>();
        
        for (ItemType itemType : ItemType.values()) {
            if (itemType.getCategory() == category) {
                items.add(itemType);
            }
        }
        
        return items.toArray(new ItemType[0]);
    }

    // You can add helper methods here like getting items by category
}

