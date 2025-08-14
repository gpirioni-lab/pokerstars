package org.cocos2dx.lib;

public interface GLViewInterface {
    Cocos2dxGLSurfaceView getGLSurfaceView();

    void runOnGLThread(Runnable runnable);
}
