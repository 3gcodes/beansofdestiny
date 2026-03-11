package com.beansofdestiny.scene;

public class SceneTransition {
    public final String targetSceneId;
    public final Direction entryDirection;

    public SceneTransition(String targetSceneId, Direction entryDirection) {
        this.targetSceneId = targetSceneId;
        this.entryDirection = entryDirection;
    }
}
