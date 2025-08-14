package org.cocos2dx.lib;

import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public class Cocos2dxRenderer implements GLSurfaceView.Renderer {
    private static final long NANOSECONDSPERMICROSECOND = 1000000;
    private static final long NANOSECONDSPERSECOND = 1000000000;
    private static long sAnimationInterval = 16666666;
    private long mLastTickInNanoSeconds;
    private boolean mNativeInitCompleted;
    private int mScreenHeight;
    private int mScreenWidth;
    protected long viewId;

    public Cocos2dxRenderer() {
        this.mNativeInitCompleted = false;
        this.viewId = 0;
    }

    private static native void nativeDeleteBackward();

    public static native String nativeGetCocosTree(long j10);

    private static native String nativeGetContentText();

    public static native String nativeGetRftContent(long j10);

    private static native void nativeInit(long j10, int i10, int i11);

    private static native void nativeInsertText(String str);

    private static native boolean nativeKeyEvent(int i10, boolean z10);

    private static native void nativeOnPause(long j10);

    private static native void nativeOnResume(long j10);

    private static native void nativeOnSurfaceChanged(long j10, int i10, int i11);

    private static native void nativeRender(long j10);

    private static native void nativeTouchesBegin(long j10, int i10, float f10, float f11);

    private static native void nativeTouchesCancel(long j10, int[] iArr, float[] fArr, float[] fArr2);

    private static native void nativeTouchesEnd(long j10, int i10, float f10, float f11);

    private static native void nativeTouchesMove(long j10, int[] iArr, float[] fArr, float[] fArr2);

    public static void setAnimationInterval(float f10) {
        sAnimationInterval = (long) (f10 * 1.0E9f);
    }

    public String getCocosTree() {
        String nativeGetCocosTree;
        synchronized (Cocos2dxRenderer.class) {
            nativeGetCocosTree = nativeGetCocosTree(this.viewId);
        }
        return nativeGetCocosTree;
    }

    public String getContentText() {
        return nativeGetContentText();
    }

    public String getRftContent() {
        String nativeGetRftContent;
        synchronized (Cocos2dxRenderer.class) {
            nativeGetRftContent = nativeGetRftContent(this.viewId);
        }
        return nativeGetRftContent;
    }

    public void handleActionCancel(int[] iArr, float[] fArr, float[] fArr2) {
        synchronized (Cocos2dxRenderer.class) {
            nativeTouchesCancel(this.viewId, iArr, fArr, fArr2);
        }
    }

    public void handleActionDown(int i10, float f10, float f11) {
        synchronized (Cocos2dxRenderer.class) {
            nativeTouchesBegin(this.viewId, i10, f10, f11);
        }
    }

    public void handleActionMove(int[] iArr, float[] fArr, float[] fArr2) {
        synchronized (Cocos2dxRenderer.class) {
            nativeTouchesMove(this.viewId, iArr, fArr, fArr2);
        }
    }

    public void handleActionUp(int i10, float f10, float f11) {
        synchronized (Cocos2dxRenderer.class) {
            nativeTouchesEnd(this.viewId, i10, f10, f11);
        }
    }

    public void handleDeleteBackward() {
        nativeDeleteBackward();
    }

    public void handleInsertText(String str) {
        nativeInsertText(str);
    }

    public void handleKeyDown(int i10) {
        synchronized (Cocos2dxRenderer.class) {
            nativeKeyEvent(i10, true);
        }
    }

    public void handleKeyUp(int i10) {
        synchronized (Cocos2dxRenderer.class) {
            nativeKeyEvent(i10, false);
        }
    }

    public void handleOnPause() {
        if (this.mNativeInitCompleted) {
            Cocos2dxHelper.onEnterBackground();
            synchronized (Cocos2dxRenderer.class) {
                nativeOnPause(this.viewId);
            }
        }
    }

    public void handleOnResume() {
        Cocos2dxHelper.onEnterForeground();
        synchronized (Cocos2dxRenderer.class) {
            nativeOnResume(this.viewId);
        }
    }

    public void onDrawFrame(GL10 gl10) {
        if (((double) sAnimationInterval) <= 1.6666666666666666E7d) {
            render();
            return;
        }
        long nanoTime = System.nanoTime() - this.mLastTickInNanoSeconds;
        long j10 = sAnimationInterval;
        if (nanoTime < j10) {
            try {
                Thread.sleep((j10 - nanoTime) / 1000000);
            } catch (Exception unused) {
            }
        }
        this.mLastTickInNanoSeconds = System.nanoTime();
        render();
    }

    public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
        synchronized (Cocos2dxRenderer.class) {
            nativeOnSurfaceChanged(this.viewId, i10, i11);
        }
    }

    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        synchronized (Cocos2dxRenderer.class) {
            nativeInit(this.viewId, this.mScreenWidth, this.mScreenHeight);
        }
        this.mLastTickInNanoSeconds = System.nanoTime();
        this.mNativeInitCompleted = true;
    }

    public void render() {
        synchronized (Cocos2dxRenderer.class) {
            nativeRender(this.viewId);
        }
    }

    public void setScreenWidthAndHeight(int i10, int i11) {
        if (!this.mNativeInitCompleted) {
            this.mScreenWidth = i10;
            this.mScreenHeight = i11;
        }
    }

    public Cocos2dxRenderer(long j10) {
        this.mNativeInitCompleted = false;
        this.viewId = j10;
    }
}
