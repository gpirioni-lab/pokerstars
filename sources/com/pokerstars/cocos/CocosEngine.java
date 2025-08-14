package com.pokerstars.cocos;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import org.cocos2dx.lib.Cocos2dxGLSurfaceView;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.lib.Cocos2dxRenderer;

public class CocosEngine implements Cocos2dxHelper.Cocos2dxHelperListener {
    private static WeakReference<Context> theContext = new WeakReference<>((Object) null);
    private static CocosEngine theOne;
    private String currentClientId;
    /* access modifiers changed from: private */
    public HashMap<String, GLSurfaceInfo> glViews = new HashMap<>();

    private CocosEngine() {
        Cocos2dxHelper.init(theContext.get(), this);
    }

    public static void createInstance() {
        theOne = new CocosEngine();
    }

    public static CocosEngine instance() {
        return theOne;
    }

    private static final boolean isAndroidEmulator() {
        String str = Build.PRODUCT;
        if (str == null || (!str.equals("sdk") && !str.contains("_sdk") && !str.contains("sdk_"))) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public void runDelayedGLCommands(final String str) {
        Cocos2dxGLSurfaceView cocos2dxGLSurfaceView;
        GLSurfaceInfo gLSurfaceInfo = this.glViews.get(str);
        if (gLSurfaceInfo != null && (cocos2dxGLSurfaceView = gLSurfaceInfo.view) != null) {
            cocos2dxGLSurfaceView.post(new Runnable() {
                public void run() {
                    GLSurfaceInfo gLSurfaceInfo = (GLSurfaceInfo) CocosEngine.this.glViews.get(str);
                    if (gLSurfaceInfo != null && gLSurfaceInfo.view != null) {
                        while (true) {
                            Runnable poll = gLSurfaceInfo.delayedQueue.poll();
                            if (poll != null) {
                                gLSurfaceInfo.view.queueEvent(poll);
                            } else {
                                gLSurfaceInfo.surfaceReady = true;
                                return;
                            }
                        }
                    }
                }
            });
        }
    }

    public static void setContext(Context context) {
        theContext = new WeakReference<>(context);
    }

    public void onDestroy(String str) {
        GLSurfaceInfo gLSurfaceInfo = this.glViews.get(str);
        if (gLSurfaceInfo != null && gLSurfaceInfo.view != null) {
            gLSurfaceInfo.view = null;
            gLSurfaceInfo.surfaceReady = false;
        }
    }

    public void onPause(String str) {
        Cocos2dxGLSurfaceView cocos2dxGLSurfaceView;
        GLSurfaceInfo gLSurfaceInfo = this.glViews.get(str);
        if (!(gLSurfaceInfo == null || (cocos2dxGLSurfaceView = gLSurfaceInfo.view) == null)) {
            cocos2dxGLSurfaceView.onPause();
        }
        if (this.currentClientId == str) {
            this.currentClientId = null;
        }
        Cocos2dxHelper.onPause();
    }

    public Cocos2dxGLSurfaceView onResume(ViewGroup viewGroup, Activity activity, final String str) {
        Cocos2dxGLSurfaceView cocos2dxGLSurfaceView;
        Cocos2dxHelper.setActivity(activity);
        this.currentClientId = str;
        GLSurfaceInfo gLSurfaceInfo = this.glViews.get(str);
        if (gLSurfaceInfo == null || (cocos2dxGLSurfaceView = gLSurfaceInfo.view) == null) {
            Cocos2dxGLSurfaceView cocos2dxGLSurfaceView2 = new Cocos2dxGLSurfaceView(activity);
            if (isAndroidEmulator()) {
                cocos2dxGLSurfaceView2.setEGLConfigChooser(8, 8, 8, 8, 16, 0);
            }
            cocos2dxGLSurfaceView2.setPreserveEGLContextOnPause(true);
            if (gLSurfaceInfo == null) {
                GLSurfaceInfo gLSurfaceInfo2 = new GLSurfaceInfo(cocos2dxGLSurfaceView2);
                this.glViews.put(str, gLSurfaceInfo2);
                gLSurfaceInfo = gLSurfaceInfo2;
            } else {
                gLSurfaceInfo.view = cocos2dxGLSurfaceView2;
            }
            cocos2dxGLSurfaceView2.setCocos2dxRenderer(new Cocos2dxRenderer(1) {
                public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
                    super.onSurfaceCreated(gl10, eGLConfig);
                    CocosEngine.this.runDelayedGLCommands(str);
                }
            });
            viewGroup.addView(cocos2dxGLSurfaceView2, new ViewGroup.LayoutParams(-1, -1));
        } else {
            gLSurfaceInfo.surfaceReady = false;
            cocos2dxGLSurfaceView.queueEvent(new Runnable() {
                public void run() {
                    CocosEngine.this.runDelayedGLCommands(str);
                }
            });
        }
        Cocos2dxHelper.onResume();
        gLSurfaceInfo.view.onResume();
        return gLSurfaceInfo.view;
    }

    public void runOnGLThread(Runnable runnable, String str) {
        GLSurfaceInfo gLSurfaceInfo = this.glViews.get(str);
        if (gLSurfaceInfo == null) {
            gLSurfaceInfo = new GLSurfaceInfo();
            this.glViews.put(str, gLSurfaceInfo);
        }
        if (gLSurfaceInfo.surfaceReady) {
            gLSurfaceInfo.view.queueEvent(runnable);
        } else {
            gLSurfaceInfo.delayedQueue.add(runnable);
        }
    }

    public void showDialog(String str, String str2) {
    }

    private class GLSurfaceInfo {
        public final Queue<Runnable> delayedQueue = new LinkedList();
        public boolean surfaceReady;
        public Cocos2dxGLSurfaceView view;

        public GLSurfaceInfo() {
        }

        public GLSurfaceInfo(Cocos2dxGLSurfaceView cocos2dxGLSurfaceView) {
            this.view = cocos2dxGLSurfaceView;
        }
    }

    public void runOnGLThread(Runnable runnable) {
        String str = this.currentClientId;
        if (str != null) {
            runOnGLThread(runnable, str);
        }
    }
}
