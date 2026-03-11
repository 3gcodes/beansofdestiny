package com.beansofdestiny.scene;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.beansofdestiny.entity.items.Apple;
import com.beansofdestiny.entity.items.plants.Plant;
import com.beansofdestiny.entity.items.Stump;
import com.beansofdestiny.entity.items.plants.Tulip;
import com.beansofdestiny.npcs.Enemy;
import com.beansofdestiny.entity.player.Player;
import com.beansofdestiny.tilemap.TileMap;

public class HomeScene extends GameScene {

    private static final float WIDTH = 400;
    private static final float HEIGHT = 400;

    private final Vector3 worldCoords = new Vector3();

    public HomeScene() {
        super(WIDTH, HEIGHT);
    }

    @Override
    public void create(SpriteBatch batch, OrthographicCamera camera) {
        FitViewport viewport = new FitViewport(320, 180, camera);
        stage = new Stage(viewport, batch);
        tileMap = new TileMap(new Texture(Gdx.files.internal("home.png")), 25, 25);
        stage.addActor(new Enemy(200, 100, 16));
        stage.addActor(new Apple(new Texture(Gdx.files.internal("apple.png")), 150, 150));
        stage.addActor(new Apple(new Texture(Gdx.files.internal("apple.png")), 200, 170));
        stage.addActor(new Apple(new Texture(Gdx.files.internal("apple.png")), 100, 200));
        stage.addActor(new Apple(new Texture(Gdx.files.internal("apple.png")), 150, 120));
        stage.addActor(new Stump(new Texture(Gdx.files.internal("stump.png")), 100, 120));

        this.camera = camera;

    }

    @Override
    public void initInput() {
        super.initInput();

        InputMultiplexer multiplexer = (InputMultiplexer) Gdx.input.getInputProcessor();
        multiplexer.addProcessor(0, new InputAdapter() {
            @Override
            public boolean touchDown(int screenX, int screenY, int pointer, int button) {
                System.out.println("Clicked the mouse");
                camera.unproject(worldCoords.set(screenX, screenY, 0));

                int tileX = (int) (worldCoords.x / tileMap.getTileSize());
                int tileY = (int) (worldCoords.y / tileMap.getTileSize());

                Player player = findPlayer();
                int playerTileX = (int) ((player.getX() + player.getWidth() / 2) / tileMap.getTileSize());
                int playerTileY = (int) ((player.getY() + player.getHeight() / 2) / tileMap.getTileSize());

                int dx = Math.abs(tileX - playerTileX);
                int dy = Math.abs(tileY - playerTileY);
                boolean isAdjacent = (dx + dy == 1);

                if (isAdjacent) {
                    float worldX = tileX * tileMap.getTileSize();
                    float worldY = tileY * tileMap.getTileSize();

                    stage.addActor(new Tulip(tileMap.getTiles(), worldX, worldY));
                }
                return true;
            }
        });
    }

    @Override
    public SceneTransition checkTransitions(float delta) {
        Player player = findPlayer();
        if (player == null) {
            return null;
        }

        float px = player.getX();
        if (px + player.getWidth() > WIDTH) {
            return new SceneTransition("desert", Direction.WEST);
        }
        return null;
    }

    @Override
    public void render(SpriteBatch batch, OrthographicCamera camera) {
        stage.getViewport().apply();
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        tileMap.draw(batch);
        batch.end();
        stage.draw();
        debugRenderer.render(stage);
    }

    @Override
    public void dispose() {
        for (Actor actor : stage.getActors()) {
            if (actor instanceof Enemy) {
                ((Enemy) actor).dispose();
            }
        }

        stage.dispose();
        tileMap.dispose();

    }
}
