//import com.badlogic.gdx.Game;
//import com.badlogic.gdx.Gdx;
//import com.badlogic.gdx.graphics.GL20;
//import com.badlogic.gdx.scenes.scene2d.Stage;
//import com.badlogic.gdx.utils.Array;
//import com.badlogic.gdx.utils.viewport.ScreenViewport;
//
//import entities.Bin;
//import entities.Item;
//import managers.ItemManager;
//import managers.SortingManager;
//
//public class SortingScreen extends BaseScreen {
//
//    private ItemManager itemManager;
//    private SortingManager sortingManager;
//    private Stage stage;
//    private Array<Bin> bins;
//
//    public SortingScreen(Game game, ItemManager itemManager) {
//        super(game);
//        this.itemManager = itemManager;
//        this.stage = new Stage(new ScreenViewport());
//        this.bins = itemManager.getBins();
//        this.sortingManager = new SortingManager(itemManager.getItems(), bins, stage);
//
//        Gdx.input.setInputProcessor(sortingManager);
//
//        for (Item item : itemManager.getItems()) {
//            stage.addActor(item);
//        }
//        for (Bin bin : bins) {
//            stage.addActor(bin);
//        }
//    }
//    }
//
//    @Override
//    public void update(float delta) {
//        stage.act(delta);
//    }
//
//    @Override
//    public void render(float delta) {
//        Gdx.gl.glClearColor(0, 0, 0, 1);
//        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
//
//        stage.draw();
//    }
//
//    @Override
//    public void dispose() {
//        stage.dispose();
//    }
//}
