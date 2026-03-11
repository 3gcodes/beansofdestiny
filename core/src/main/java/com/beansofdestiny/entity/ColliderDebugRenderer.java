package com.beansofdestiny.entity;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;

public class ColliderDebugRenderer {
    private final ShapeRenderer shapeRenderer = new ShapeRenderer();
    private boolean enabled = true;
    private final Rectangle tempBounds = new Rectangle();

    public void toggle() {
        enabled = !enabled;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void render(Stage stage) {
        if (!enabled) return;

        shapeRenderer.setProjectionMatrix(stage.getCamera().combined);

        Gdx.gl.glLineWidth(3f);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(Color.RED);

        for (Actor actor : stage.getActors()) {
            Collider collider = Collider.get(actor);
            if (collider == null) continue;

            collider.getBounds(tempBounds);
            shapeRenderer.rect(tempBounds.x, tempBounds.y, tempBounds.width, tempBounds.height);
        }

        shapeRenderer.end();
    }

    public void dispose() {
        shapeRenderer.dispose();
    }
}
