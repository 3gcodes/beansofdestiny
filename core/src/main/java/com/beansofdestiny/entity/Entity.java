package com.beansofdestiny.entity;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.utils.Disposable;

public abstract class Entity extends Actor implements Disposable {

    private final String id;

    public Entity(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public float getSortY() {
        return getY();
    }
}
