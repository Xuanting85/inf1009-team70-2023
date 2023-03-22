//package managers;
//
//import com.badlogic.gdx.Gdx;
//import com.badlogic.gdx.InputAdapter;
//import com.badlogic.gdx.math.Vector2;
//import com.badlogic.gdx.scenes.scene2d.Stage;
//import com.badlogic.gdx.utils.Array;
//import entities.ItemCategory;
//import entities.Bin;
//import entities.Item;
//import java.util.ArrayList;
//import java.util.List;
//
//public class SortingManager extends InputAdapter {
//    private Array<Item> items;
//    private Array<Bin> bins;
//    private Stage stage;
//    private Item selectedItem;
//    private Vector2 touchOffset = new Vector2();
//
//    public SortingManager(Array<Item> items, Array<Bin> bins, Stage stage) {
//        this.items = items;
//        this.bins = bins;
//
//        for (Item item : items) {
//            stage.addActor(item);
//        }
//
//        for (Bin bin : bins) {
//            stage.addActor(bin);
//        }
//    }
//
//    @Override
//    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
//        Vector2 touchPos = stage.screenToStageCoordinates(new Vector2(screenX, screenY));
//        for (Item item : items) {
//            if (item.getBoundingBox().contains(touchPos)) {
//                selectedItem = item;
//                touchOffset.set(touchPos.x - item.getX(), touchPos.y - item.getY());
//                return true;
//            }
//        }
//        return false;
//    }
//
//    @Override
//    public boolean touchDragged(int screenX, int screenY, int pointer) {
//        if (selectedItem != null) {
//            Vector2 touchPos = stage.screenToStageCoordinates(new Vector2(screenX, screenY));
//            selectedItem.setPosition(touchPos.x - touchOffset.x, touchPos.y - touchOffset.y);
//        }
//        return selectedItem != null;
//    }
//
//    @Override
//    public boolean touchUp(int screenX, int screenY, int pointer, int button) {
//        if (selectedItem != null) {
//            Vector2 touchPos = stage.screenToStageCoordinates(new Vector2(screenX, screenY));
//            checkCollisionWithBins();
//            selectedItem = null;
//            return true;
//        }
//        return false;
//    }
//    private void checkCollisionWithBins() {
//        for (Bin bin : bins) {
//            if (selectedItem.getBoundingBox().overlaps(bin.getBoundingBox()) &&
//                selectedItem.getItemType().getCategory() == bin.getCategory()) {
//                System.out.println("Boom");
//                items.remove(selectedItem);
//                selectedItem.remove(); // Remove the selected item from the stage
//                break;
//            }
//        }
//    }
//
//    // Add other methods for handling input and collisions
//
//
//
//
//
////    private void checkCollisionWithBins() {
////        if (selectedItem.getBoundingRectangle().overlaps(donationBin.getBoundingRectangle()) &&
////            selectedItem.getItemType().getCategory() == ItemCategory.DONATION) {
////            System.out.println("Boom");
////            items.remove(selectedItem);
////        } else if (selectedItem.getBoundingRectangle().overlaps(eWasteBin.getBoundingRectangle()) &&
////            selectedItem.getItemType().getCategory() == ItemCategory.E_WASTE) {
////            System.out.println("Boom");
////            items.remove(selectedItem);
////        } else if (selectedItem.getBoundingRectangle().overlaps(nonRecyclableBin.getBoundingRectangle()) &&
////            selectedItem.getItemType().getCategory() == ItemCategory.NON_RECYCLABLE) {
////            System.out.println("Boom");
////            items.remove(selectedItem);
////        } else if (selectedItem.getBoundingRectangle().overlaps(recyclableBin.getBoundingRectangle()) &&
////            selectedItem.getItemType().getCategory() == ItemCategory.RECYCLABLE) {
////            System.out.println("Boom");
////            items.remove(selectedItem);
////        }
////    }
//}
//
