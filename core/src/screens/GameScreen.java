package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.ScreenUtils;
import com.team70.game.BaseClass;

import entities.Items;
import entities.Player;

public class GameScreen extends ScreenAdapter {

 private BaseClass game;
 private SpriteBatch batch;
 private Texture gameBg;
 private Player player;
 private Items items;
 private BitmapFont font;
 private Stage stage;
<<<<<<< HEAD
 private TextButton backButton;
=======
    private TextButton backButton;
>>>>>>> master
 public GameScreen(BaseClass game) {
  this.game = game;
  player = new Player(450, 0, 64, 64, 10);
  items = new Items(0, Gdx.graphics.getHeight() - 64, 64, 64);

 }

 @Override
 public void show() {

  batch = new SpriteBatch();
  gameBg = new Texture(Gdx.files.internal("images/gameBackground.png"));
  font = new BitmapFont();


//  Button startBtn = new TextButton("START GAME",game.getSkin(),"small");
  Gdx.input.setInputProcessor(new InputAdapter() {
   @Override
   public boolean touchDown(int x, int y, int pointer, int button) {
	   SortingScreen sortingScreen = new SortingScreen(game, items);
       game.setScreen(sortingScreen);
    return true;
   }
  });
//  Ground.initPlatform();adding a back button
  stage = new Stage();
<<<<<<< HEAD
  backButton = new TextButton("Back", game.getSkin());
  backButton.setPosition(800,600);
  backButton.addListener(new ChangeListener() {
   @Override
   public void changed(ChangeEvent event, Actor actor) {
    game.setScreen(new MenuScreen(game));
   }
  });

  stage.addActor(backButton);
  Gdx.input.setInputProcessor(stage);
 }

 @Override
 public void render(float delta) {
     ScreenUtils.clear(Color.OLIVE);
     batch.begin();
     batch.draw(gameBg, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

     // Render the item scores
     font.draw(batch, "Item Scores:", 10, Gdx.graphics.getHeight() - 10);
     for (int i = 0; i < items.getTextures().length; i++) {
         String itemName = items.getTextures()[i].toString();
         int itemScore = items.getItemScores()[i];
         font.draw(batch, itemName + ": " + itemScore, 10, Gdx.graphics.getHeight() - 30 - 20*i);
     }

     // Render the player and items

     player.update(items);
     player.render();
     items.render(delta, player);
     stage.act(delta);
     stage.draw();
=======
//  backButton = new TextButton("Back", game.getSkin());
//  backButton.setPosition(800,600);
//  backButton.addListener(new ChangeListener() {
//   @Override
//   public void changed(ChangeEvent event, Actor actor) {
//    game.setScreen(new MenuScreen(game));
//   }
//  });
//
//  stage.addActor(backButton);
//  Gdx.input.setInputProcessor(stage);
 }

 @Override
 public void render(float delta) {
     ScreenUtils.clear(Color.OLIVE);
     batch.begin();
     batch.draw(gameBg, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
     
     // Render the item scores
     font.draw(batch, "Item Scores:", 10, Gdx.graphics.getHeight() - 10);
     for (int i = 0; i < items.getTextures().length; i++) {
         String itemName = items.getTextures()[i].toString();
         int itemScore = items.getItemScores()[i];
         font.draw(batch, itemName + ": " + itemScore, 10, Gdx.graphics.getHeight() - 30 - 20*i);
     }

     // Render the player and items
     
     player.update(items);
     player.render();
     items.render(delta, player);
  stage.act(delta);
  stage.draw();
>>>>>>> master

     batch.end();
 }

 @Override
 public void hide() {
  Gdx.input.setInputProcessor(null);
 }

 @Override
 public void dispose() {
  gameBg.dispose();
  batch.dispose();
  font.dispose();
 }

}