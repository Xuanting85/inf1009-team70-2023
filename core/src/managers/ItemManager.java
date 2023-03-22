package managers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;
import entities.*;
import screens.AudioManager;
import factories.*;

import java.util.ArrayList;
import java.util.List;

public class ItemManager {
    private List<Item> items;
    private Player player;
    private int[] itemScores;
    private AudioManager audioManager = AudioManager.getInstance();

    // Factories
    private DonationItemFactory donationItemFactory;
    private EWasteItemFactory eWasteItemFactory;
    private NonRecyclableItemFactory nonRecyclableItemFactory;
    private RecyclableItemFactory recyclableItemFactory;

    public ItemManager(Player player) {
        this.player = player;
        this.items = new ArrayList<>();
        this.itemScores = new int[24]; // assuming 24 different item types

        // Initialize factories
        donationItemFactory = new DonationItemFactory();
        eWasteItemFactory = new EWasteItemFactory();
        nonRecyclableItemFactory = new NonRecyclableItemFactory();
        recyclableItemFactory = new RecyclableItemFactory();
        
        // Spawn initial items
        int initialItemCount = 5;
        for (int i = 0; i < initialItemCount; i++) {
            spawnItem();
        }
    
    }
    
    

    public void update(float delta) {
        // Update items and check for collision
        List<Item> itemsToRemove = new ArrayList<>();// Create a list to store items to be removed
        List<Item> itemsToKeep = new ArrayList<>();// Create a list to store items to be respawned in Sorting Screen
        for (Item item : items) {
            if (item instanceof Collidable) {
                Collidable collidableItem = (Collidable) item;
                item.update(delta);

                if (collidableItem.checkCollision(player) ) {
                    System.out.println("Boom");
                    audioManager.playEffect();
                    itemScores[item.getItemType().ordinal()]++;
                    itemsToKeep.add(item); // Add the item to the list of items to be removed
                    itemsToRemove.add(item);
                }
                else if (item.getY() + item.getHeight() < 0) {
                    itemsToRemove.add(item); // Add the item to the list of items to be removed
                }
            }
        }
        // Remove items from the list
        items.removeAll(itemsToRemove);

//        // Respawn items that are to be kept in Sorting Screen
//        for (Item item : itemsToKeep) {
//            spawnItem();
//        }

        // Spawn new items if there are less than 5 on screen
        int maxItems = 5;
        if (items.size() < maxItems) {
            spawnItem();
        }
    }

    public void clearItems() {
        items.clear();
    }


    public void render(SpriteBatch batch) {
        for (Item item : items) {
            item.render(batch);
        }
    }

    public void spawnItem() {
        ItemType itemType;
        float x;
        float y;

        // Get the number of items in each category
        int donationItemCount = ItemType.getDonationItems().length;
        int eWasteItemCount = ItemType.getEWasteItems().length;
        int nonRecyclableItemCount = ItemType.getNonRecyclableItems().length;
        int recyclableItemCount = ItemType.getRecyclableItems().length;

        // Select a random category
        int categoryIndex = MathUtils.random(0, 3);

        // Select a random item from the category
        switch (categoryIndex) {
            case 0:
                itemType = ItemType.getDonationItems()[MathUtils.random(donationItemCount - 1)];
                break;
            case 1:
                itemType = ItemType.getEWasteItems()[MathUtils.random(eWasteItemCount - 1)];
                break;
            case 2:
                itemType = ItemType.getNonRecyclableItems()[MathUtils.random(nonRecyclableItemCount - 1)];
                break;
            default:
                itemType = ItemType.getRecyclableItems()[MathUtils.random(recyclableItemCount - 1)];
                break;
        }

        x = MathUtils.random(0, Gdx.graphics.getWidth() - itemType.getWidth());
        y = MathUtils.random(Gdx.graphics.getHeight(), 2 * Gdx.graphics.getHeight());

        switch (itemType.getCategory()) {
            case DONATION:
                items.add(donationItemFactory.createItem(x, y, itemType));
                break;
            case E_WASTE:
                items.add(eWasteItemFactory.createItem(x, y, itemType));
                break;
            case NON_RECYCLABLE:
                items.add(nonRecyclableItemFactory.createItem(x, y, itemType));
                break;
            case RECYCLABLE:
                items.add(recyclableItemFactory.createItem(x, y, itemType));
                break;
        }
    }
    
    public void spawnCollectedItems(int[] itemCounts) {
        for (int i = 0; i < itemCounts.length; i++) { // changed from itemScores.length to itemCounts.length
            ItemType itemType = ItemType.values()[i];
            int itemCount = itemCounts[i];
        for (int i = 0; i < itemScores.length; i++) {
            ItemType itemType = ItemType.values()[i];
            int itemCount = itemScores[i];
            
            for (int j = 0; j < itemCount; j++) {
                spawnSpecificItem(itemType);
            }
        }
    }

    public void spawnSpecificItem(ItemType itemType) {
        float x = Gdx.graphics.getWidth() / 2f - itemType.getWidth() / 2f;
        float y = 20f;
        Item item = null;
        TextureRegion textureRegion = new TextureRegion(itemType.getTexture()); // Create a texture region from the texture of the item type
        
        switch (itemType.getCategory()) {
            case DONATION:
                item = donationItemFactory.createItem(x, y, itemType);
                item.setTextureRegion(textureRegion); // Set the texture region of the item
                break;
            case E_WASTE:
                item = eWasteItemFactory.createItem(x, y, itemType);
                item.setTextureRegion(textureRegion); // Set the texture region of the item
                break;
            case NON_RECYCLABLE:
                item = nonRecyclableItemFactory.createItem(x, y, itemType);
                item.setTextureRegion(textureRegion); // Set the texture region of the item
                break;
            case RECYCLABLE:
                item = recyclableItemFactory.createItem(x, y, itemType);
                item.setTextureRegion(textureRegion); // Set the texture region of the item
                break;
        }

        if (item != null) {
            item.setItemType(itemType); // Set the item type
            items.add(item);
        // Create the items at fixed positions at the bottom middle of the screen
        float x = Gdx.graphics.getWidth() / 2f - itemType.getWidth() / 2f;
        float y = 20f;

        switch (itemType.getCategory()) {
            case DONATION:
                items.add(donationItemFactory.createItem(x, y, itemType));
                break;
            case E_WASTE:
                items.add(eWasteItemFactory.createItem(x, y, itemType));
                break;
            case NON_RECYCLABLE:
                items.add(nonRecyclableItemFactory.createItem(x, y, itemType));
                break;
            case RECYCLABLE:
                items.add(recyclableItemFactory.createItem(x, y, itemType));
                break;
        }
    }




    public int[] getItemScores() {
        return itemScores;
    }
    
    
}
